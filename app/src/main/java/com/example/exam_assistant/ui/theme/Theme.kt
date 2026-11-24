package com.example.exam_assistant.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF255489),
    primaryContainer = Color(0xFFD7E6FA),
    onPrimaryContainer = Color(0xFF102743),
    tertiaryContainer = Color(0xFFCFEBDA),
    onTertiaryContainer = Color(0xFF143723),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFA9CBFA),
    onPrimary = Color(0xFF0C315B),
    primaryContainer = Color(0xFF233F61),
    onPrimaryContainer = Color(0xFFD7E6FA),
    tertiaryContainer = Color(0xFF204C35),
    onTertiaryContainer = Color(0xFFCEF4DA),
)

@Composable
fun QuizRandomTheme(darkMode: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkMode) DarkColors else LightColors,
        typography = Typography,
        content = content,
    )
}
