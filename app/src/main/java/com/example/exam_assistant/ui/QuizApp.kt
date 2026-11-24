package com.example.exam_assistant.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.exam_assistant.ui.screens.HomeScreen
import com.example.exam_assistant.ui.screens.QuizScreen
import com.example.exam_assistant.ui.screens.SettingsScreen
import com.example.exam_assistant.ui.screens.WrongAnswersScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizApp(state: QuizUiState, viewModel: QuizViewModel, onAnswerFeedback: () -> Unit) {
    val title = when (state.screen) {
        Screen.HOME -> "QuizRandom"
        Screen.QUIZ -> if (state.round?.mode == PracticeMode.WRONG_ANSWERS) "错题重练" else "随机刷题"
        Screen.WRONG_ANSWERS -> "错题列表"
        Screen.SETTINGS -> "设置"
    }
    val canGoBack = state.screen != Screen.HOME
    BackHandler(enabled = canGoBack || state.busy) { viewModel.goBack() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (canGoBack) {
                        TextButton(onClick = viewModel::goBack, enabled = !state.busy) {
                            Text("返回")
                        }
                    }
                },
            )
        },
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Column(Modifier.widthIn(max = 640.dp).fillMaxSize()) {
                state.error?.let { message ->
                    Surface(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = MaterialTheme.shapes.medium,
                    ) {
                        Text(
                            text = message,
                            modifier = Modifier.padding(12.dp)
                                .semantics { liveRegion = LiveRegionMode.Polite },
                            color = MaterialTheme.colorScheme.onErrorContainer,
                        )
                    }
                }
                when (state.screen) {
                    Screen.HOME -> HomeScreen(
                        state = state,
                        onStart = { viewModel.startRound(PracticeMode.RANDOM) },
                        onWrongAnswers = viewModel::openWrongAnswers,
                        onClear = viewModel::clearRecords,
                        onSettings = viewModel::openSettings,
                        onRetry = viewModel::observeRecords,
                    )
                    Screen.QUIZ -> state.round?.let { round ->
                        QuizScreen(
                            round = round,
                            settings = state.settings,
                            busy = state.busy,
                            onAnswer = { questionId, index ->
                                if (viewModel.selectAnswer(questionId, index) && state.settings.vibrate) {
                                    onAnswerFeedback()
                                }
                            },
                            onSubmit = { questionId ->
                                if (viewModel.submitAnswer(questionId) && state.settings.vibrate) {
                                    onAnswerFeedback()
                                }
                            },
                            onSave = viewModel::saveAnswer,
                            onNext = viewModel::nextQuestion,
                            onRestart = { viewModel.startRound(round.mode) },
                            onSettings = viewModel::openSettings,
                            onBack = viewModel::goBack,
                        )
                    }
                    Screen.WRONG_ANSWERS -> WrongAnswersScreen(
                        questions = state.wrongQuestions,
                        enabled = state.ready && !state.busy,
                        onStart = { viewModel.startRound(PracticeMode.WRONG_ANSWERS) },
                    )
                    Screen.SETTINGS -> SettingsScreen(
                        settings = state.settings,
                        enabled = state.settingsLoaded && !state.busy,
                        onChange = viewModel::setSetting,
                    )
                }
            }
        }
    }
}
