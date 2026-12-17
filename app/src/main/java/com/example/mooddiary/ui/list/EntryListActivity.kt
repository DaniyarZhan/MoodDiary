package com.example.mooddiary.ui.list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mooddiary.data.local.DatabaseProvider
import com.example.mooddiary.data.remote.MockRemoteDataSource
import com.example.mooddiary.data.repository.MoodRepositoryImplement
import com.example.mooddiary.ui.entry.AddEntryActivity
import com.example.mooddiary.ui.theme.MoodDiaryTheme
import com.example.mooddiary.utils.AuthUtils
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay
import com.example.mooddiary.utils.SettingsManager

/**
 * Активность списка записей
 */
class EntryListActivity : ComponentActivity() {

    /**
     * Метод для создания активности списка записей
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = DatabaseProvider.getDatabase(this)
        val remoteDataSource = MockRemoteDataSource()
        val repository = MoodRepositoryImplement(
            database.tagDao(),
            database.moodEntryDao(),
            remoteDataSource
        )

        setContent {
            val viewModel : EntryListViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return EntryListViewModel(repository) as T
                    }
                }
            )
            MoodDiaryTheme {
                EntryListScreen(
                    viewModel = viewModel,
                    onEntryActivity = { entry ->
                        // Переход на редактирование (передаем ID через Intent)
                        IntentActivities.intentParamHelper(this,AddEntryActivity::class.java,"entryId",entry.id)
                    },
                    onAddActivity = {
                        IntentActivities.intentHelper(this, AddEntryActivity::class.java)
                    }
                )
            }
        }
    }

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onResume() {
        super.onResume()
        val userId = AuthUtils.currentUserId()
        if (SettingsManager.isMusicEnabled(this, userId))
            MediaPlay.start()
    }

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onPause() {
        super.onPause()
        MediaPlay.pause()
    }
}