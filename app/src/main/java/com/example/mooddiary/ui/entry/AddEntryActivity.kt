package com.example.mooddiary.ui.entry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mooddiary.data.local.DatabaseProvider
import com.example.mooddiary.data.remote.MockRemoteDataSource
import com.example.mooddiary.data.repository.MoodRepositoryImplement
import com.example.mooddiary.ui.theme.MoodDiaryTheme
import com.example.mooddiary.utils.AuthUtils
import com.example.mooddiary.utils.MediaPlay
import com.example.mooddiary.utils.SettingsManager

/**
 * Активность окна добавления записи
 */
class AddEntryActivity : ComponentActivity() {

    /**
     * Метод для создания активности добавления записи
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
            val viewModel: AddEntryViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return AddEntryViewModel(repository) as T
                    }
                }
            )

            val entryId = intent.getLongExtra("entryId", -1L)
            if (entryId != -1L) {
                viewModel.loadEntry(entryId)
            }

            MoodDiaryTheme {
                AddEntryScreen(
                    viewModel = viewModel,
                    onNavigateBack = {
                        finish()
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
        if (SettingsManager.isMusicEnabled(this, userId)) {
            MediaPlay.start()
        }
    }

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onPause() {
        super.onPause()
        MediaPlay.pause()
    }
}