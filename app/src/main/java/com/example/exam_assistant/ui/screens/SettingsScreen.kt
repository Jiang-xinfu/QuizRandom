package com.example.exam_assistant.ui.screens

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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.exam_assistant.data.local.QuizSettings
import com.example.exam_assistant.data.local.Setting

@Composable
fun SettingsScreen(
    settings: QuizSettings,
    enabled: Boolean,
    onChange: (Setting, Boolean) -> Unit,
) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        SettingRow("只抽未做过的题", settings.onlyUnanswered, enabled) {
            onChange(Setting.ONLY_UNANSWERED, it)
        }
        HorizontalDivider()
        SettingRow("深色模式", settings.darkMode, enabled) {
            onChange(Setting.DARK_MODE, it)
        }
        HorizontalDivider()
        SettingRow("显示解析", settings.showExplanation, enabled) {
            onChange(Setting.SHOW_EXPLANATION, it)
        }
        HorizontalDivider()
        SettingRow("答题时震动", settings.vibrate, enabled) {
            onChange(Setting.VIBRATE, it)
        }
    }
}

@Composable
private fun SettingRow(label: String, checked: Boolean, enabled: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .toggleable(value = checked, enabled = enabled, role = Role.Switch, onValueChange = onChange)
            .heightIn(min = 64.dp)
            .padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = null, enabled = enabled)
    }
}
