package com.example.mooddiary.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.mooddiary.data.local.converter.LocalDateConverter
import com.example.mooddiary.data.local.dao.IMoodEntryDao
import com.example.mooddiary.data.local.dao.ITagDao
import com.example.mooddiary.data.local.entity.EntryTagReference
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.local.entity.Tag

/**
 * База данных, нужен для объединения Dao, Entities и Converters,
 * Version = 1 (обновление происходит изменением версии на другие значения)
 * TypeConverters нужен для классов с конвертерами, иначе Room не преобразует данные
 */
@Database(
    entities = [MoodEntry::class, Tag::class, EntryTagReference::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(LocalDateConverter::class)
abstract class MoodDatabase : RoomDatabase() {
    /**
     * Функция для создания DAO записи через интерфейс DAO
     */
    abstract fun moodEntryDao(): IMoodEntryDao

    /**
     * Функция для создания DAO тега через интерфейс DAO
     */
    abstract fun tagDao(): ITagDao
}