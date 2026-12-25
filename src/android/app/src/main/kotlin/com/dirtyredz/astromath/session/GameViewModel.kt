package com.dirtyredz.astromath.session

import android.os.SystemClock
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dirtyredz.astromath.audio.*
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.math.ProblemGenerator
import com.dirtyredz.astromath.players.Cadet
import com.dirtyredz.astromath.storage.GuestStore
import kotlinx.coroutines.*

enum class Screen { HUB, LOCKER, FLIGHT, PAUSE, SAVING, FAILED, RESULTS }

class GameViewModel(
    private val store: GuestStore,
    private val now: () -> Long = SystemClock::elapsedRealtime,
    private val io: CoroutineDispatcher = Dispatchers.IO,
    scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate),
    private val music: MusicPlayer = PatrolPlayer(scope),
) : ViewModel(scope) {
    private val audio = GameAudio()
    private var foreground = false
    var cadet by mutableStateOf(store.cadet())
        private set
    var screen by mutableStateOf(Screen.HUB)
        private set
    private val records = mutableStateMapOf<Int, Int>()
    val best get() = records[cadet.grade]?.let { points ->
        points.coerceAtMost(RunEngine.MAX_SCORE) / RunEngine.HIT_POINTS * RunEngine.HIT_POINTS
    }
    var phase by mutableStateOf(Phase.AIM)
        private set
    var frame by mutableLongStateOf(0)
        private set
    lateinit var flight: CockpitEngine
        private set

    init {
        viewModelScope.launch {
            val saved = withContext(io) { store.records() } ?: return@launch
            saved.forEach { (grade, value) -> records.getOrPut(grade) { value } }
        }
    }

    private fun navigate(destination: Screen) {
        screen = destination
        syncMusic()
    }

    private fun syncMusic() {
        music.setPlaying(foreground && cadet.music && (screen == Screen.HUB || screen == Screen.FLIGHT))
    }

    fun configure(value: Cadet) {
        cadet = value
        store.save(value)
        audio.enabled = foreground && !value.muted
        syncMusic()
    }

    fun visibility(active: Boolean) {
        foreground = active
        audio.enabled = active && !cadet.muted
        syncMusic()
        if (screen == Screen.FLIGHT) {
            if (active) flight.resume(now()) else flight.pause()
        }
    }

    fun locker() { navigate(Screen.LOCKER) }
    fun hub() { navigate(Screen.HUB) }

    fun start() {
        flight = CockpitEngine(RunEngine(ProblemGenerator().patrol(cadet.grade)))
        phase = Phase.AIM
        resume()
        audio.play(Cue.START)
    }

    fun pause() {
        flight.pause()
        navigate(Screen.PAUSE)
    }

    fun resume() {
        navigate(Screen.FLIGHT)
        if (foreground) flight.resume(now())
    }

    fun update(action: CockpitEngine.() -> Unit = {}) {
        if (!foreground || screen != Screen.FLIGHT) return
        flight.tick(now())
        flight.action()
        frame++
        if (phase == flight.phase) return
        phase = flight.phase
        when (phase) {
            Phase.HIT, Phase.CORRECTED -> audio.play(Cue.BOLT)
            Phase.MISS -> audio.play(Cue.MISS)
            Phase.RETRY, Phase.REVEAL -> audio.play(Cue.KNOCK)
            Phase.DONE -> save()
            Phase.AIM -> Unit
        }
    }

    fun save() {
        navigate(Screen.SAVING)
        val grade = cadet.grade
        val score = flight.run.score
        viewModelScope.launch {
            val best = withContext(io) { store.complete(grade, score) }
            if (best == null) {
                navigate(Screen.FAILED)
                return@launch
            }
            records[grade] = best
            navigate(Screen.RESULTS)
            audio.play(Cue.COMPLETE)
        }
    }

    override fun onCleared() {
        music.close()
        audio.release()
        store.close()
    }
}
