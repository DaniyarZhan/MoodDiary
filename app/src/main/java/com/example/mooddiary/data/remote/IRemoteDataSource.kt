package com.example.mooddiary.data.remote

import com.example.mooddiary.data.local.entity.MoodEntry

/**
 * Интерфейс для работы с удаленным источником данных.
 * Позволяет абстрагироваться от конкретной реализации удаленной БД
 */
interface IRemoteDataSource {
    /**
     * Сделаны две похожие функции, чтобы либо отправлялись блок записей,
     * а при проблемах с каким-либо из ресурсов (интернет, память и т.д.)\
     * отправлялись по одной записи
     */
    /**
     * Отправляет одну запись в облако
     * @param entry запись
     */
    suspend fun uploadEntry(entry: MoodEntry)

    /**
     * Отправляет пакет записей в облако
     * @param entries список записей
     */
    suspend fun uploadEntries(entries: List<MoodEntry>)

    /**
     * Загружает записи пользователя из облака.
     * @param userId идентификатор пользователя
     * @return возвращается список записей пользователя из удаленной БД
     */
    suspend fun fetchEntries(userId: String): List<MoodEntry>
}