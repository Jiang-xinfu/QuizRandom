package com.example.exam_assistant.ui

import com.example.exam_assistant.data.Question
import com.example.exam_assistant.data.local.AnswerRecord
import com.example.exam_assistant.data.local.QuizSettings

enum class Screen {
    HOME, QUIZ, WRONG_ANSWERS, SETTINGS,
}

enum class PracticeMode {
    RANDOM, WRONG_ANSWERS,
}

enum class OptionResult {
    DEFAULT, SELECTED, CORRECT, INCORRECT,
}

data class QuizRound(
    val mode: PracticeMode,
    val questions: List<Question>,
    val position: Int = 0,
    val selectedIndices: Set<Int> = emptySet(),
    val wasCorrect: Boolean? = null,
    val answerSaved: Boolean = false,
    val correctCount: Int = 0,
) {
    val currentQuestion: Question? get() = questions.getOrNull(position)

    fun optionResult(index: Int): OptionResult = when {
        wasCorrect == null -> if (index in selectedIndices) OptionResult.SELECTED else OptionResult.DEFAULT
        currentQuestion?.correctAnswerIndices?.contains(index) == true -> OptionResult.CORRECT
        index in selectedIndices -> OptionResult.INCORRECT
        else -> OptionResult.DEFAULT
    }
}

data class QuizUiState(
    val totalQuestions: Int,
    val screen: Screen = Screen.HOME,
    val settings: QuizSettings = QuizSettings(),
    val settingsLoaded: Boolean = false,
    val records: List<AnswerRecord>? = null,
    val recordsFailed: Boolean = false,
    val wrongQuestions: List<Question> = emptyList(),
    val round: QuizRound? = null,
    val busy: Boolean = false,
    val error: String? = null,
) {
    val ready: Boolean get() = settingsLoaded && records != null
    val answeredQuestions: Int get() = records.orEmpty().size
    val accuracy: Double?
        get() {
            val attempts = records.orEmpty().sumOf(AnswerRecord::attemptCount)
            if (attempts == 0L) return null
            return records.orEmpty().sumOf(AnswerRecord::correctCount).toDouble() / attempts
        }
}
