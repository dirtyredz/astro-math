package com.dirtyredz.astromath.audio

import android.media.AudioAttributes
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

fun interface MusicPlayer : AutoCloseable {
    fun setPlaying(active: Boolean)
    override fun close() {}
}

class PatrolPlayer(private val scope: CoroutineScope) : MusicPlayer {
    private var track: AudioTrack? = null
    private var preparing = false
    private var requested = false

    override fun setPlaying(active: Boolean) {
        if (requested == active) return
        requested = active
        val ready = track
        if (!active) {
            ready?.pause()
        } else if (ready != null) {
            ready.play()
        } else if (!preparing) {
            preparing = true
            scope.launch {
                val samples = withContext(Dispatchers.Default) { patrolMusic() }
                preparing = false
                track = staticTrack(samples, AudioAttributes.CONTENT_TYPE_MUSIC).apply {
                    setLoopPoints(0, samples.size, -1)
                    if (requested) play()
                }
            }
        }
    }

    override fun close() {
        requested = false
        track?.release()
        track = null
    }
}
