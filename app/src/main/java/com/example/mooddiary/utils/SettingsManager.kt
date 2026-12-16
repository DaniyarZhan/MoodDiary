package com.example.mooddiary.utils

import android.content.Context
import androidx.core.content.edit

/**
 * Менеджер настроек приложения (хранит флаг музыки в SharedPreferences).
 */
object SettingsManager {
    private const val PREFS_NAME = "mood_diary_settings"
    private const val KEY_MUSIC_ENABLED = "music_enabled"

    fun isMusicEnabled(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_MUSIC_ENABLED, true) // по умолчанию true
    }

    fun setMusicEnabled(context: Context, enabled: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit { putBoolean(KEY_MUSIC_ENABLED, enabled) }
    }
}