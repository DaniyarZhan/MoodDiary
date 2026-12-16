package com.example.mooddiary.utils

import android.R.attr.progress
import android.content.Context
import android.media.MediaPlayer
import com.example.mooddiary.R
import kotlin.math.log10

/**
 * Объект, созданный для работы с музыкальным плеером
 * Можно подключать в разных активностях
 */
object MediaPlay {
    private var player: MediaPlayer? = null

    /**
     * Метод для инициализации медиаплеера
     * @param context Контекст, где должно включаться
     */
    fun init(context: Context) {
        if (player == null) {
            player = MediaPlayer.create(context.applicationContext, R.raw.shade)?.apply {
                val volume = log10(1f + 9f * progress)
                setVolume(volume, volume)
                isLooping = true
            }
        }
    }

    /**
     * Метод для включения медиаплеера
     */
    fun start() = player?.let {
        if (!it.isPlaying)
            it.start()
    }

    /**
     * Метод для приостановления медиаплеера
     */
    fun pause() = player?.let {
        if (it.isPlaying)
            it.pause()
    }

    /**
     * Метод, позволяющий отключить медиаплеер при закрытии программы
     */
    fun release() {
        player?.release()
        player = null
    }
}