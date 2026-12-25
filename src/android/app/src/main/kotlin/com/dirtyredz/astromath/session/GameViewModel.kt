package com.dirtyredz.astromath.session

import android.app.Application
import android.database.SQLException
import android.os.SystemClock
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dirtyredz.astromath.audio.*
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.math.ProblemGenerator
import com.dirtyredz.astromath.players.Cadet
import com.dirtyredz.astromath.storage.GameDatabase
import kotlinx.coroutines.*

enum class Screen { HUB, LOCKER, FLIGHT, PAUSE, SAVING, FAILED, RESULTS }

class GameViewModel(app: Application) : AndroidViewModel(app) {
    private val store = GameDatabase(app)
    private val audio = GameAudio()
    private var foreground = false
    var cadet by mutableStateOf(store.cadet())
        private set
    var screen by mutableStateOf(Screen.HUB)
        private set
    var best by mutableIntStateOf(0)
        private set
    var phase by mutableStateOf(Phase.AIM)
        private set
    var frame by mutableLongStateOf(0)
        private set
    lateinit var flight: CockpitEngine
        private set

    fun configure(value: Cadet) {
        cadet = value
        store.save(value)
        audio.enabled = foreground && !value.muted
    }

    fun visibility(active: Boolean) {
        foreground = active
        audio.enabled = active && !cadet.muted
        if (screen == Screen.FLIGHT) {
            if (active) flight.resume(SystemClock.elapsedRealtime()) else flight.pause()
        }
    }

    fun locker() { screen = Screen.LOCKER }
    fun hub() { screen = Screen.HUB }

    fun start() {
        flight = CockpitEngine(RunEngine(ProblemGenerator().patrol(cadet.grade)))
        phase = Phase.AIM
        resume()
        audio.play(Cue.START)
    }

    fun pause() {
        flight.pause()
        screen = Screen.PAUSE
    }

    fun resume() {
        screen = Screen.FLIGHT
        if (foreground) flight.resume(SystemClock.elapsedRealtime())
    }

    fun update(action: CockpitEngine.() -> Unit = {}) {
        if (!foreground || screen != Screen.FLIGHT) return
        flight.tick(SystemClock.elapsedRealtime())
        flight.action()
        frame++
        if (phase == flight.phase) return
        phase = flight.phase
        when (phase) {
            Phase.HIT, Phase.CORRECTED -> audio.play(Cue.BOLT)
            Phase.RETRY, Phase.REVEAL -> audio.play(Cue.MISS)
            Phase.DODGE -> audio.play(Cue.WARNING)
            Phase.IMPACT -> audio.play(Cue.KNOCK)
            Phase.EVADED -> audio.play(Cue.CLEAR)
            Phase.DONE -> save()
            Phase.AIM -> Unit
        }
    }

    fun save() {
        screen = Screen.SAVING
        val grade = cadet.grade
        val score = flight.run.score
        viewModelScope.launch {
            try {
                best = withContext(Dispatchers.IO) { store.complete(grade, score) }
                screen = Screen.RESULTS
                audio.play(Cue.COMPLETE)
            } catch (_: SQLException) {
                screen = Screen.FAILED
            }
        }
    }

    override fun onCleared() {
        audio.release()
        store.close()
    }
}
