package com.example.mooddiary.data.remote

import android.util.Log
import com.example.mooddiary.data.local.entity.MoodEntry

/**
 * Заглушка (Moq) для удаленного источника данных.
 * Имитирует работу с Firebase, чтобы можно было тестировать логику
 * синхронизации без реального подключения к интернету.
 */
class MockRemoteDataSource : IRemoteDataSource {
    private val TAG = "MockRemote"

    override suspend fun uploadEntry(entry: MoodEntry) {
        Log.d(TAG, "✅ Отправка записи в Firebase: ${entry.date}, настроение: ${entry.moodLevel}")
        // Имитация задержки сети (чтобы увидеть, как работает suspend)
        kotlinx.coroutines.delay(500)
    }

    override suspend fun uploadEntries(entries: List<MoodEntry>) {
        Log.d(TAG, "✅ Пакетная отправка ${entries.size} записей в Firebase")
        kotlinx.coroutines.delay(1000)
    }

    override suspend fun fetchEntries(userId: String): List<MoodEntry> {
        Log.d(TAG, "📥 Загрузка записей из Firebase для пользователя: $userId")
        kotlinx.coroutines.delay(500)
        return emptyList() // Пока возвращаем пустой список (имитация, что в облаке ничего нет)
    }
}