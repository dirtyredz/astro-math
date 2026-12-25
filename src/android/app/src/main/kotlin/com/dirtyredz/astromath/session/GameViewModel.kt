package com.dirtyredz.astromath.session

import android.database.SQLException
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
) : ViewModel(scope) {
    private val audio = GameAudio()
    private var foreground = false
    var cadet by mutableStateOf(store.cadet())
        private set
    var screen by mutableStateOf(Screen.HUB)
        private set
    private val records = mutableStateMapOf<Int, Int>()
    val best get() = records[cadet.grade]
    var phase by mutableStateOf(Phase.AIM)
        private set
    var frame by mutableLongStateOf(0)
        private set
    lateinit var flight: CockpitEngine
        private set

    init {
        viewModelScope.launch {
            val saved = try {
                withContext(io) { store.records() }
            } catch (_: SQLException) {
                return@launch
            }
            saved.forEach { (grade, value) -> records.getOrPut(grade) { value } }
        }
    }

    fun configure(value: Cadet) {
        cadet = value
        store.save(value)
        audio.enabled = foreground && !value.muted
    }

    fun visibility(active: Boolean) {
        foreground = active
        audio.enabled = active && !cadet.muted
        if (screen == Screen.FLIGHT) {
            if (active) flight.resume(now()) else flight.pause()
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
                records[grade] = withContext(io) { store.complete(grade, score) }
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
