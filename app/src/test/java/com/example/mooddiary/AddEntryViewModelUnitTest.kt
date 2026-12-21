package com.example.mooddiary

import com.example.mooddiary.data.local.entity.EntryWithTags
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.repository.IMoodRepository
import com.example.mooddiary.ui.entry.AddEntryViewModel
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

/**
 * Юнит-тесты для валидации ViewModel
 */
class AddEntryViewModelTest {

    private val fakeRepo = object : IMoodRepository {
        override fun getEntriesForPeriod(startDate: LocalDate, endDate: LocalDate) = flowOf(emptyList<MoodEntry>())
        override suspend fun saveEntry(entry: MoodEntry): Result<Unit> = Result.success(Unit)
        override suspend fun saveEntryWithTags(entry: MoodEntry, tagIds: List<Long>): Result<Unit> = Result.success(Unit)
        override suspend fun getEntryById(entryId: Long): MoodEntry? = null
        override fun getAllTags() = flowOf(emptyList<com.example.mooddiary.data.local.entity.Tag>())
        override fun getAverageMood(startDate: LocalDate, endDate: LocalDate) = flowOf(null)
        override fun getMoodDistribution(startDate: LocalDate, endDate: LocalDate) = flowOf(emptyList<com.example.mooddiary.data.local.entity.MoodLevelCount>())
        override fun getEntriesWithTagsForPeriod(startDate: LocalDate, endDate: LocalDate) = flowOf(emptyList<EntryWithTags>())
        override suspend fun syncData(userId: String) {}
        override suspend fun deleteEntry(entry: MoodEntry) {}
    }

    @Test
    fun onMoodLevelChanged_validRange_updatesState() {
        val vm = AddEntryViewModel(fakeRepo)
        vm.onMoodLevelChanged(5)
        assertEquals(5, vm.uiState.value.moodLevel)
    }

    @Test
    fun onMoodLevelChanged_outOfRange_ignored() {
        val vm = AddEntryViewModel(fakeRepo)
        vm.onMoodLevelChanged(10)
        assertEquals(3, vm.uiState.value.moodLevel) // значение по умолчанию
    }
}