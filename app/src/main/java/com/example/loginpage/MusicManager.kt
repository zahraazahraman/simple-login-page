package com.example.loginpage

import android.content.Context
import android.media.MediaPlayer

object MusicManager {
    private var mediaPlayer: MediaPlayer? = null
    var isPlaying: Boolean = false
        private set

    fun toggleMusic(context: Context) {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(context.applicationContext, R.raw.bg_music)
            mediaPlayer?.isLooping = true
        }

        if (mediaPlayer?.isPlaying == true) {
            mediaPlayer?.pause()
            isPlaying = false
        } else {
            mediaPlayer?.start()
            isPlaying = true
        }
    }

    fun isMusicActive(): Boolean {
        return mediaPlayer?.isPlaying ?: false
    }

    fun updateVolume(volume: Float) {
        mediaPlayer?.setVolume(volume, volume)
    }
}
