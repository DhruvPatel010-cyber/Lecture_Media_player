package com.example.lecture2

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.media.MediaPlayer

class MyService : Service() {
    lateinit var mediaPlayer: MediaPlayer
    override fun onBind(intent: Intent): IBinder {
        TODO("Return the communication channel to the service.")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (!this::mediaPlayer.isInitialized){
            mediaPlayer = MediaPlayer.create(this, R.raw.song)
        }
        if (intent != null) {
            val strData = intent.getStringExtra("ServiceData")
            if (strData == "PlayPause"){
                if (!mediaPlayer.isPlaying)
                    mediaPlayer.start()
                else
                    mediaPlayer.pause()
            }
        } else {
            mediaPlayer.start()
        }
        return START_STICKY
    }

    override fun onDestroy() {
        mediaPlayer.stop()
        super.onDestroy()
    }
}