package com.example.mooddiary.ui.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.local.entity.MoodLevelCount
import com.example.mooddiary.data.repository.IMoodRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate

/**
 * ViewModel для экрана аналитики.
 * @param repository Репозиторий настроения
 */
class AnalyticsViewModel(
    repository: IMoodRepository
) : ViewModel() {

    private val endDate = LocalDate.now()
    private val startDate = endDate.minusDays(30)

    val averageMood: StateFlow<Double?> = repository
        .getAverageMood(startDate, endDate)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val moodDistribution: StateFlow<List<MoodLevelCount>> = repository
        .getMoodDistribution(startDate, endDate)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val entries: StateFlow<List<MoodEntry>> = repository
        .getEntriesForPeriod(startDate, endDate)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}