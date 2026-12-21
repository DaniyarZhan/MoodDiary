package com.example.mooddiary

import com.example.mooddiary.data.local.converter.LocalDateConverter
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

/**
 * Юнит-тесты для конвертера дат
 */
class LocalDateConverterUnitTest {
    private val converter = LocalDateConverter()

    @Test
    fun convertLocalDateToLong_andBack() {
        val date = LocalDate.of(2026, 1, 15)
        val long = converter.toDay(date)
        val back = converter.fromDay(long)
        assertEquals(date, back)
    }

    @Test
    fun convertNull_returnsNull() {
        assertEquals(null, converter.toDay(null))
        assertEquals(null, converter.fromDay(null))
    }
}