package com.example.mooddiary.utils

import android.content.Context
import androidx.core.content.edit

/**
 * Менеджер настроек приложения (хранит флаг музыки в SharedPreferences).
 */
object SettingsManager {
    private const val PREFS_NAME = "mood_diary_settings"
    private const val KEY_MUSIC_ENABLED = "music_enabled"

    /**
     * Ключ для пользователя
     * @param userId Идентификатор пользователя
     * @return Строка ключа пользователя
     */
    private fun keyForUser(userId: String) = "${KEY_MUSIC_ENABLED}_$userId"
    /**
     * Функция для проверки включения фоновой музыки
     * @param context Контекст, откуда идет запрос на функцию
     * @param userId Идентификатор пользователя
     * @return Булева функции
      */
    fun isMusicEnabled(context: Context, userId: String?): Boolean {
        if (userId.isNullOrEmpty()) return true
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(keyForUser(userId), true)
    }

    /**
     * Функция установки ползунка фоновой музыки в настройках
     */
    fun setMusicEnabled(context: Context, userId: String?, enabled: Boolean) {
        if (userId.isNullOrEmpty()) return
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit { putBoolean(keyForUser(userId), enabled) }
    }
}