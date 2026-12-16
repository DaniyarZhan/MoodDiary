package com.example.mooddiary.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.repository.IMoodRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate

class EntryListViewModel (
    val repository: IMoodRepository
) : ViewModel() {
    private val startDate = LocalDate.now().minusDays(30)
    private val endDate = LocalDate.now()

    val entries: StateFlow<List<MoodEntry>> = repository
        .getEntriesForPeriod(startDate, endDate)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}