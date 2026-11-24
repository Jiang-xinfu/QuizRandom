package com.example.exam_assistant.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.example.exam_assistant.data.QuestionType
import com.example.exam_assistant.data.local.QuizSettings
import com.example.exam_assistant.ui.OptionResult
import com.example.exam_assistant.ui.PracticeMode
import com.example.exam_assistant.ui.QuizRound

@Composable
fun QuizScreen(
    round: QuizRound,
    settings: QuizSettings,
    busy: Boolean,
    onAnswer: (String, Int) -> Unit,
    onSubmit: (String) -> Unit,
    onSave: () -> Unit,
    onNext: (String) -> Unit,
    onRestart: () -> Unit,
    onSettings: () -> Unit,
    onBack: () -> Unit,
) {
    val question = round.currentQuestion
    if (question == null) {
        RoundEnd(round, settings, busy, onRestart, onSettings, onBack)
        return
    }
    val multipleChoice = question.type == QuestionType.MULTIPLE_CHOICE

    Column(Modifier.fillMaxSize()) {
        key(question.id) {
            Column(
                modifier = Modifier.weight(1f).fillMaxWidth()
                    .verticalScroll(rememberScrollState()).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    "第 ${round.position + 1} / ${round.questions.size} 题 · ${question.type.label}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                LinearProgressIndicator(
                    progress = { (round.position + 1f) / round.questions.size },
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(question.stem, style = MaterialTheme.typography.headlineSmall)
                question.options.forEachIndexed { index, text ->
                    AnswerOption(
                        letter = ('A' + index).toString(),
                        text = text,
                        result = round.optionResult(index),
                        enabled = !busy && round.wasCorrect == null,
                        multipleChoice = multipleChoice,
                        selected = index in round.selectedIndices,
                        onClick = { onAnswer(question.id, index) },
                    )
                }
                round.wasCorrect?.let { wasCorrect ->
                    val answer = question.correctAnswerIndices.sorted().joinToString("、") {
                        ('A' + it).toString()
                    }
                    Text(
                        if (wasCorrect) "回答正确" else "回答错误，正确答案为 $answer",
                        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                        style = MaterialTheme.typography.titleMedium,
                        color = if (wasCorrect) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.error
                        },
                    )
                    if (settings.showExplanation && !question.explanation.isNullOrBlank()) {
                        Text("解析", style = MaterialTheme.typography.titleMedium)
                        Text(question.explanation, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
        if (round.wasCorrect != null) {
            val label = when {
                busy -> "保存中…"
                !round.answerSaved -> "重试保存"
                round.position == round.questions.lastIndex -> "完成本轮"
                else -> "下一题"
            }
            Button(
                onClick = {
                    if (round.answerSaved) onNext(question.id) else onSave()
                },
                enabled = !busy,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            ) {
                Text(label)
            }
        } else if (multipleChoice) {
            Button(
                onClick = { onSubmit(question.id) },
                enabled = !busy && round.selectedIndices.isNotEmpty(),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            ) {
                Text("提交答案")
            }
        }
    }
}

@Composable
private fun AnswerOption(
    letter: String,
    text: String,
    result: OptionResult,
    enabled: Boolean,
    multipleChoice: Boolean,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val (container, content) = when (result) {
        OptionResult.DEFAULT -> colors.surface to colors.onSurface
        OptionResult.SELECTED -> colors.primaryContainer to colors.onPrimaryContainer
        OptionResult.CORRECT -> colors.tertiaryContainer to colors.onTertiaryContainer
        OptionResult.INCORRECT -> colors.errorContainer to colors.onErrorContainer
    }
    val interaction = if (multipleChoice) {
        Modifier.toggleable(
            value = selected,
            enabled = enabled,
            role = Role.Checkbox,
            onValueChange = { onClick() },
        )
    } else {
        Modifier.clickable(enabled = enabled, role = Role.Button, onClick = onClick)
    }
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = container,
        contentColor = content,
        border = if (result == OptionResult.DEFAULT) BorderStroke(1.dp, colors.outlineVariant) else null,
    ) {
        Row(
            modifier = interaction
                .semantics {
                    when (result) {
                        OptionResult.CORRECT -> stateDescription = "正确答案"
                        OptionResult.INCORRECT -> stateDescription = "选错"
                        OptionResult.DEFAULT, OptionResult.SELECTED -> Unit
                    }
                }
                .heightIn(min = 52.dp).padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (multipleChoice) {
                Checkbox(checked = selected, onCheckedChange = null, enabled = enabled)
            }
            Text(letter, style = MaterialTheme.typography.titleSmall)
            Text(text, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun RoundEnd(
    round: QuizRound,
    settings: QuizSettings,
    busy: Boolean,
    onRestart: () -> Unit,
    onSettings: () -> Unit,
    onBack: () -> Unit,
) {
    val empty = round.questions.isEmpty()
    val wrongPractice = round.mode == PracticeMode.WRONG_ANSWERS
    val message = when {
        !empty -> "本轮答对 ${round.correctCount} / ${round.questions.size} 题。"
        wrongPractice -> "当前没有最近一次答错的题目。"
        settings.onlyUnanswered -> "所有题目都已做过。关闭「只抽未做过的题」即可重新练习。"
        else -> "题库中暂无题目。"
    }
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            if (empty) "暂无可练习题目" else "本轮完成",
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(message, style = MaterialTheme.typography.bodyLarge)
        if (!empty || (!wrongPractice && settings.onlyUnanswered)) {
            Button(
                onClick = if (empty) onSettings else onRestart,
                enabled = !busy,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(if (empty) "前往设置" else "再来一轮")
            }
        }
        OutlinedButton(onClick = onBack, enabled = !busy, modifier = Modifier.fillMaxWidth()) {
            Text(if (wrongPractice) "返回错题列表" else "返回首页")
        }
    }
}
