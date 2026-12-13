package com.example.mooddiary.ui.entry

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mooddiary.ui.home.HomeActivity
import com.example.mooddiary.data.local.DatabaseProvider
import com.example.mooddiary.data.remote.MockRemoteDataSource
import com.example.mooddiary.data.repository.MoodRepositoryImplement
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay

/**
 * Активность окна добавления записи
 */
class AddEntryActivity : AppCompatActivity() {

    /**
     * Метод для создания активности добавления записи
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = DatabaseProvider.getDatabase(this)
        val remoteDataSource = MockRemoteDataSource()
        val repository = MoodRepositoryImplement(database.moodEntryDao(), remoteDataSource)

        setContent {
            val viewModel: AddEntryViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return AddEntryViewModel(repository) as T
                    }
                }
            )
            AddEntryScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    IntentActivities.intentHelper(this, HomeActivity::class.java)
                    finish()
                }
            )
        }
    }

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onResume() {
        super.onResume()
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