package com.example.mooddiary.data.local.entity

import androidx.room.*
import java.time.LocalDate

/**
 * Сущность БД, работающая с записями настроения
 */
@Entity(tableName = "mood_entries")
data class MoodEntry (
    @PrimaryKey(true)
    val id: Long = 0,

    val userId: String? = null,

    val date: LocalDate, //дата, к которой относится запись
    val moodLevel: Int, //уровень настроения
    val emoji: String? = null, //эмодзи
    val note: String? = null,
    val createdAt: Long = System.currentTimeMillis(), //создана
    val updatedAt: Long = System.currentTimeMillis(), //обновлена
    val isSynced: Boolean = false //нужен для обработки с FireBase БД
)
