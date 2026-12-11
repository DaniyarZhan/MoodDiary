package com.example.mooddiary.data.local.converter

import androidx.room.TypeConverter
import java.time.LocalDate
import java.time.LocalDate.ofEpochDay

/**
 * Конвертер для Room по работе с типом LocalDate(используем её, так как там DateOnly + не важен часовой пояс).
 * Room умеет хранить только простые типы данных, поэтому любую дату нужно переводить в Long.
 */
class LocalDateConverter {
    /**
     * Специальная аннотация библиотеки Room для преображения простых типов данных в сложные
     * @param value Значение в виде Long?, то есть может быть пустым
     * @return Возвращает в виде LocalDate?, то есть может быть пустым
     */
    @TypeConverter
    fun fromDay(value: Long?): LocalDate? {
        return value?.let { ofEpochDay(it) }
    }
    /**
     * Специальная аннотация библиотеки Room для преображения сложных типов данных в простые
     * @param date Значение в виде LocalDate?, то есть может быть пустым
     * @return Возвращает в виде Long?, то есть может быть пустым
     */
    @TypeConverter
    fun toDay(date: LocalDate?): Long? {
        return date?.toEpochDay()
    }
}