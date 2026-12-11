package com.example.mooddiary.data.local.entity

import androidx.room.*
import java.time.LocalDate

/**
 * Сущность БД, работающая с записями настроения
 * @param id Идентификатор записи, автоматическое создание
 * @param userId Идентификатор пользователя, создавшего запись
 * @param date Дата записи, к которой приурочена
 * @param moodLevel Уровень настроения (будет сделан позже)
 * @param emoji Эмодзи
 * @param note Текст записи
 * @param createdAt Дата создания
 * @param updatedAt Дата обновления
 * @param isSynced Флажок, нужный для определения нахождения в удаленной БД
 */
@Entity(tableName = "mood_entries")
data class MoodEntry (
    @PrimaryKey(true)
    val id: Long = 0,
    val userId: String? = null,
    val date: LocalDate,
    val moodLevel: Int,
    val emoji: String? = null,
    val note: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)
