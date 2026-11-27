package com.example.mooddiary.data.local.entity

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

/**
 * Класс для связи тегированных записей с библиотекой Room
 * @param entry Запись
 * @param tags Список тегов, связанных с записью
 */
data class EntryWithTags (
    /**
     * Берет все поля из этой сущности
     */
    @Embedded val entry: MoodEntry,
    /**
     * Relation связывает данные в Room по столбцам
     * parentColumn = "id" — по какому полю искать в MoodEntry
     * entityColumn = "id" — по какому полю искать в Tag
     *
     * Junction создает связь Join в Room через EntryTagReference
     * parentColumn = "entryId" — колонка в промежуточной таблице, ссылающаяся на запись.
     * entityColumn = "tagId" — колонка в промежуточной таблице, ссылающаяся на тег.
     *
     * Т.е. parentColumn связываем с parentColumn,
     * а entityColumn с entityColumn
     */
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = EntryTagReference::class,
            parentColumn = "entryId",
            entityColumn = "tagId"
        )
    )
    val tags: List<Tag>//список тегов, в которых осуществляется связь записей с тегами
)