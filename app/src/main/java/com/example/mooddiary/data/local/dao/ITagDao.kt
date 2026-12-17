package com.example.mooddiary.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.mooddiary.data.local.entity.Tag
import kotlinx.coroutines.flow.Flow

/**
 * DAO для работы с тегами.
 */
@Dao
interface ITagDao {
    /**
     * Возвращает все теги.
     * @return Список тегов
     */
    @Query("SELECT * FROM tags ORDER BY id ASC")
    fun getAllTags(): Flow<List<Tag>>

    /**
     * Вставляет теги (если тег с таким id уже есть — заменяет).
     * @param tags Список тегов
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTags(tags: List<Tag>)

    /**
     * Возвращает тег по названию.
     * @param name Название тега
     * @return Тег
     */
    @Query("SELECT * FROM tags WHERE name = :name LIMIT 1")
    suspend fun getTagByName(name: String): Tag?
}