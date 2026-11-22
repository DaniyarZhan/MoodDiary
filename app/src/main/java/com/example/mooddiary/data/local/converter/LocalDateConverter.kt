package com.example.mooddiary.data.local.converter

import androidx.room.TypeConverter
import java.time.LocalDate
import java.time.LocalDate.ofEpochDay

/**
 * Конвертер для Room по работе с типом LocalDate(используем её, так как там DateOnly).
 * Room умеет хранить только простые типы данных, поэтому любую дату нужно переводить в Long.
 */
class LocalDateConverter {
    /**
     * Специальная аннотация библиотеки Room для преображения сложных типов данных в простые
     */
    @TypeConverter
    fun fromDay(value: Long?): LocalDate? {
        return value?.let { ofEpochDay(it) }
    }

    @TypeConverter
    fun toDay(date: LocalDate?): Long? {
        return date?.toEpochDay()
    }
}