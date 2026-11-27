package com.example.mooddiary.data.local.entity

import androidx.room.*
import java.time.LocalDate

/**
 * Сущность БД, работающая с записями настроения
 * @param id Идентификатор записи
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

    val date: LocalDate, //дата, к которой относится запись
    val moodLevel: Int, //уровень настроения
    val emoji: String? = null, //эмодзи
    val note: String? = null,
    val createdAt: Long = System.currentTimeMillis(), //создана
    val updatedAt: Long = System.currentTimeMillis(), //обновлена
    val isSynced: Boolean = false //нужен для обработки с FireBase БД
)
