package com.example.exam_assistant

import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.exam_assistant.ui.QuizApp
import com.example.exam_assistant.ui.QuizViewModel
import com.example.exam_assistant.ui.theme.QuizRandomTheme

class MainActivity : ComponentActivity() {
    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val state by viewModel.state.collectAsStateWithLifecycle()
            val darkMode = state.settings.darkMode
            LaunchedEffect(darkMode) {
                val style = SystemBarStyle.auto(0x00000000, 0x40000000) { darkMode }
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
            }
            QuizRandomTheme(darkMode = darkMode) {
                QuizApp(
                    state = state,
                    viewModel = viewModel,
                    onAnswerFeedback = ::vibrate,
                )
            }
        }
    }

    private fun vibrate() {
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            getSystemService(VibratorManager::class.java)?.defaultVibrator
        } else {
            getSystemService(Vibrator::class.java)
        }
        if (vibrator?.hasVibrator() == true) {
            vibrator.vibrate(VibrationEffect.createOneShot(35L, VibrationEffect.DEFAULT_AMPLITUDE))
        }
    }
}
