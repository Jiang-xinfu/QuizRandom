package com.example.exam_assistant.data.local

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.quizPreferences by preferencesDataStore(name = "quiz_settings")

data class QuizSettings(
    val onlyUnanswered: Boolean = true,
    val darkMode: Boolean = false,
    val showExplanation: Boolean = true,
    val vibrate: Boolean = false,
)

enum class Setting(internal val key: Preferences.Key<Boolean>) {
    ONLY_UNANSWERED(booleanPreferencesKey("only_unanswered")),
    DARK_MODE(booleanPreferencesKey("dark_mode")),
    SHOW_EXPLANATION(booleanPreferencesKey("show_explanation")),
    VIBRATE(booleanPreferencesKey("vibrate")),
}

class QuizSettingsStore(context: Context) {
    private val dataStore = context.applicationContext.quizPreferences

    val values: Flow<QuizSettings> = dataStore.data
        .catch { error ->
            if (error is IOException) emit(emptyPreferences()) else throw error
        }
        .map(::toSettings)

    suspend fun set(setting: Setting, enabled: Boolean): QuizSettings =
        toSettings(dataStore.edit { preferences -> preferences[setting.key] = enabled })

    private fun toSettings(preferences: Preferences): QuizSettings {
        val defaults = QuizSettings()
        return QuizSettings(
            onlyUnanswered = preferences[Setting.ONLY_UNANSWERED.key] ?: defaults.onlyUnanswered,
            darkMode = preferences[Setting.DARK_MODE.key] ?: defaults.darkMode,
            showExplanation = preferences[Setting.SHOW_EXPLANATION.key] ?: defaults.showExplanation,
            vibrate = preferences[Setting.VIBRATE.key] ?: defaults.vibrate,
        )
    }
}
