package com.example.exam_assistant.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.exam_assistant.data.Question
import com.example.exam_assistant.data.QuestionType
import com.example.exam_assistant.data.SampleQuestions
import com.example.exam_assistant.data.local.AnswerRecord
import com.example.exam_assistant.data.local.QuizDatabase
import com.example.exam_assistant.data.local.QuizSettingsStore
import com.example.exam_assistant.data.local.Setting
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val database = Room.databaseBuilder(
        application,
        QuizDatabase::class.java,
        "quiz.db",
    ).build()
    private val answerRecords = database.answerRecords()
    private val settingsStore = QuizSettingsStore(application)
    private val questionsById = SampleQuestions.associateBy(Question::id)
    private var recordObserver: Job? = null

    private val mutableState = MutableStateFlow(QuizUiState(totalQuestions = SampleQuestions.size))
    val state = mutableState.asStateFlow()

    init {
        observeRecords()
        viewModelScope.launch {
            settingsStore.values.collect { settings ->
                mutableState.update { it.copy(settings = settings, settingsLoaded = true) }
            }
        }
    }

    fun observeRecords() {
        if (recordObserver?.isActive == true) return
        mutableState.update { it.copy(recordsFailed = false) }
        recordObserver = viewModelScope.launch {
            answerRecords.observeAll()
                .catch { error ->
                    Log.e("QuizRandom", "Could not observe answer records", error)
                    mutableState.update {
                        it.copy(records = null, recordsFailed = true, wrongQuestions = emptyList())
                    }
                }
                .collect { records ->
                    mutableState.update {
                        it.copy(
                            records = records.filter { record -> record.questionId in questionsById },
                            wrongQuestions = wrongQuestions(records),
                        )
                    }
                }
        }
    }

    fun openWrongAnswers() {
        if (state.value.busy) return
        mutableState.update { it.copy(screen = Screen.WRONG_ANSWERS, error = null) }
    }

    fun openSettings() {
        if (state.value.busy) return
        mutableState.update { it.copy(screen = Screen.SETTINGS, round = null, error = null) }
    }

    fun goBack() {
        if (state.value.busy) return
        mutableState.update {
            val destination = if (it.round?.mode == PracticeMode.WRONG_ANSWERS) {
                Screen.WRONG_ANSWERS
            } else {
                Screen.HOME
            }
            it.copy(screen = destination, round = null, error = null)
        }
    }

    fun startRound(mode: PracticeMode) {
        val current = state.value
        if (!current.ready) return
        runOperation("开始练习失败，请重试。") {
            val records = answerRecords.getAll()
            val questions = when (mode) {
                PracticeMode.WRONG_ANSWERS -> wrongQuestions(records)
                PracticeMode.RANDOM -> {
                    if (current.settings.onlyUnanswered) {
                        val answeredIds = records.mapTo(mutableSetOf(), AnswerRecord::questionId)
                        SampleQuestions.filter { it.id !in answeredIds }
                    } else {
                        SampleQuestions
                    }
                }
            }
            mutableState.update {
                it.copy(screen = Screen.QUIZ, round = QuizRound(mode, questions.shuffled()))
            }
        }
    }

    fun selectAnswer(questionId: String, index: Int): Boolean {
        val current = state.value
        val round = current.round ?: return false
        val question = round.currentQuestion ?: return false
        if (current.busy || round.wasCorrect != null ||
            question.id != questionId || index !in question.options.indices
        ) {
            return false
        }
        if (question.type == QuestionType.MULTIPLE_CHOICE) {
            val selected = if (index in round.selectedIndices) {
                round.selectedIndices - index
            } else {
                round.selectedIndices + index
            }
            mutableState.update { it.copy(round = round.copy(selectedIndices = selected)) }
            return false
        }

        gradeAnswer(round, question, setOf(index))
        return true
    }

    fun submitAnswer(questionId: String): Boolean {
        val current = state.value
        val round = current.round ?: return false
        val question = round.currentQuestion ?: return false
        if (current.busy || round.wasCorrect != null || round.selectedIndices.isEmpty() ||
            question.id != questionId || question.type != QuestionType.MULTIPLE_CHOICE
        ) {
            return false
        }

        gradeAnswer(round, question, round.selectedIndices)
        return true
    }

    private fun gradeAnswer(round: QuizRound, question: Question, selected: Set<Int>) {
        mutableState.update {
            it.copy(round = round.copy(
                selectedIndices = selected,
                wasCorrect = selected == question.correctAnswerIndices,
            ))
        }
        saveAnswer()
    }

    fun saveAnswer() {
        val round = state.value.round ?: return
        val question = round.currentQuestion ?: return
        val wasCorrect = round.wasCorrect ?: return
        if (round.answerSaved) return
        runOperation("保存答题记录失败，请重试。") {
            answerRecords.recordAnswer(question.id, wasCorrect, System.currentTimeMillis())
            mutableState.update {
                val correctCount = round.correctCount + if (wasCorrect) 1 else 0
                it.copy(round = round.copy(answerSaved = true, correctCount = correctCount))
            }
        }
    }

    fun nextQuestion(questionId: String) {
        mutableState.update { current ->
            val round = current.round ?: return@update current
            if (current.busy || !round.answerSaved || round.currentQuestion?.id != questionId) {
                return@update current
            }
            current.copy(
                round = round.copy(
                    position = round.position + 1,
                    selectedIndices = emptySet(),
                    wasCorrect = null,
                    answerSaved = false,
                ),
                error = null,
            )
        }
    }

    fun clearRecords() {
        runOperation("清空记录失败，请重试。") { answerRecords.clear() }
    }

    fun setSetting(setting: Setting, enabled: Boolean) {
        runOperation("保存设置失败，请重试。") {
            val settings = settingsStore.set(setting, enabled)
            mutableState.update { it.copy(settings = settings) }
        }
    }

    private fun wrongQuestions(records: List<AnswerRecord>): List<Question> = records
        .filterNot(AnswerRecord::lastWasCorrect)
        .mapNotNull { questionsById[it.questionId] }

    private fun runOperation(failureMessage: String, operation: suspend () -> Unit) {
        if (state.value.busy) return
        mutableState.update { it.copy(busy = true, error = null) }
        viewModelScope.launch {
            try {
                operation()
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                Log.e("QuizRandom", failureMessage, error)
                mutableState.update { it.copy(error = failureMessage) }
            } finally {
                mutableState.update { it.copy(busy = false) }
            }
        }
    }

    override fun onCleared() {
        database.close()
    }
}
