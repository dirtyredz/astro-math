package com.dirtyredz.astromath.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack

class GameAudio {
    private val tracks = mutableMapOf<Cue, AudioTrack>()
    var enabled = false
        set(value) {
            field = value
            if (!value) tracks.values.forEach { it.stop() }
        }

    fun play(cue: Cue) {
        if (!enabled) return
        val track = tracks.getOrPut(cue) {
            val data = cue.samples()
            AudioTrack.Builder()
                .setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build())
                .setAudioFormat(AudioFormat.Builder().setSampleRate(RATE)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT).build())
                .setTransferMode(AudioTrack.MODE_STATIC)
                .setBufferSizeInBytes(data.size * 2).build().apply {
                    write(data, 0, data.size)
                }
        }
        track.stop()
        track.reloadStaticData()
        track.play()
    }

    fun release() {
        tracks.values.forEach { it.release() }
        tracks.clear()
    }
}
