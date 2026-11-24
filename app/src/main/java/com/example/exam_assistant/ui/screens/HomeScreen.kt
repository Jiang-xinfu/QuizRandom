package com.example.exam_assistant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.exam_assistant.data.QUESTION_BANK_NAME
import com.example.exam_assistant.ui.QuizUiState
import java.text.NumberFormat

@Composable
fun HomeScreen(
    state: QuizUiState,
    onStart: () -> Unit,
    onWrongAnswers: () -> Unit,
    onClear: () -> Unit,
    onSettings: () -> Unit,
    onRetry: () -> Unit,
) {
    var confirmClear by rememberSaveable { mutableStateOf(false) }
    val formatter = remember { NumberFormat.getPercentInstance() }
    val canPractice = state.ready && !state.busy

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Text(QUESTION_BANK_NAME, style = MaterialTheme.typography.headlineSmall)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Stat("总题数", state.totalQuestions.toString(), Modifier.weight(1f))
                    val answered = if (state.records == null) "—" else state.answeredQuestions.toString()
                    Stat("已做数", answered, Modifier.weight(1f))
                    Stat("正确率", state.accuracy?.let(formatter::format) ?: "—", Modifier.weight(1f))
                }
            }
        }
        if (state.recordsFailed) {
            Text("读取答题记录失败。", color = MaterialTheme.colorScheme.error)
            OutlinedButton(onClick = onRetry, modifier = Modifier.fillMaxWidth()) {
                Text("重试读取")
            }
        } else if (!state.ready) {
            Text("正在读取本地记录与设置…", style = MaterialTheme.typography.bodyMedium)
        }
        Button(onClick = onStart, enabled = canPractice, modifier = Modifier.fillMaxWidth()) {
            Text("开始刷题")
        }
        OutlinedButton(
            onClick = onWrongAnswers,
            enabled = canPractice,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("错题重练")
        }
        OutlinedButton(
            onClick = onSettings,
            enabled = state.settingsLoaded && !state.busy,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("设置")
        }
        TextButton(
            onClick = { confirmClear = true },
            enabled = canPractice,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("清空记录")
        }
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("清空答题记录？") },
            text = { Text("作答次数、正确率和错题记录都将被清空。") },
            confirmButton = {
                TextButton(onClick = {
                    confirmClear = false
                    onClear()
                }) {
                    Text("确认清空", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClear = false }) { Text("取消") }
            },
        )
    }
}

@Composable
private fun Stat(label: String, value: String, modifier: Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(value, style = MaterialTheme.typography.titleLarge)
        Text(label, style = MaterialTheme.typography.labelLarge)
    }
}
