package com.example.mooddiary.data.local.entity

/**
 * Вспомогательный класс для хранения количества записей с определённым уровнем настроения.
 */
data class MoodLevelCount(
    val moodLevel: Int,
    val count: Int
)