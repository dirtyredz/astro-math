package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.game.Attempt
import com.dirtyredz.astromath.game.RunEngine

enum class Phase(val duration: Long = Long.MAX_VALUE) {
    AIM, HIT(650), JUMP(1100), MISS(PASS_MS + 600),
    RETRY, REVEAL, CORRECTED(900), GAME_OVER(1500), DONE
}

fun approachDuration(grade: Int): Long = when (grade) {
    in 0..5 -> 25_000L
    else -> error("Unknown grade")
}

class CockpitEngine(val run: RunEngine, grade: Int) {
    companion object {
        const val MAX_SHIELDS = 3
        private const val STATIC_HOLD = 360L
    }

    var phase = Phase.AIM
        private set
    var clearMessage = "All clear!"
        private set
    var fired = 1
        private set
    val deadline = approachDuration(grade)
    private var drawnMissAge: Long? = null
    private var shotAge = 0L
    private val approachAge get() = if (phase == Phase.AIM) age else shotAge
    val approach get() = approachAge.toFloat() / deadline
    var elapsed = 0L
        private set
    private var since = 0L
    val age get() = elapsed - since
    val missMessage get() = with(run.current) {
        val reason = if (run.wrong == null) "Time’s up!" else "Missed!"
        "$reason $prompt = $answer"
    }
    var shield = MAX_SHIELDS
        private set
    private var last: Long? = null
    private var target = 0
    private var pointer: Long? = null

    fun resume(now: Long) { last = now }

    fun pause() {
        last = null
        cancel()
    }

    fun cancel() { pointer = null }

    private fun enter(next: Phase) {
        cancel()
        drawnMissAge = null
        phase = next
        since = elapsed
    }

    internal fun missDrawn(now: Long) {
        if (phase != Phase.MISS || last == null) return
        // Include time spent waiting for the canvas in elapsed, but start the shot here.
        if (drawnMissAge == null) tick(now)
        drawnMissAge = age
    }

    fun tick(now: Long, reduced: Boolean = false) {
        val previous = last ?: return
        if (now < previous) return
        last = now
        elapsed += now - previous
        when (phase) {
            Phase.AIM -> if (age >= deadline) {
                fired = 1
                shotAge = deadline
                run.answer(null)
                impact()
            }
            Phase.HIT, Phase.CORRECTED -> {
                if (run.next != null && chain() == Chain.CLEAR) enter(Phase.JUMP)
                else if (age >= phase.duration) advance()
            }
            Phase.JUMP -> if (age >= (if (reduced) STATIC_HOLD else phase.duration)) advance()
            Phase.MISS -> {
                val drawn = drawnMissAge
                // Ticks between draws share one step. Discard stalls only from MISS.
                if (drawn == null) since = elapsed
                else if (drawn < PASS_MS) {
                    val limit = minOf(drawn + 100, PASS_MS)
                    if (age > limit) since = elapsed - limit
                }
                if (age >= (if (reduced) STILL_MISS_MS else phase.duration)) impact()
            }
            Phase.GAME_OVER -> if (age >= phase.duration) {
                run.restart()
                shield = MAX_SHIELDS
                enter(Phase.AIM)
            }
            else -> Unit
        }
    }

    private fun impact() {
        shield--
        enter(when {
            shield == 0 -> Phase.GAME_OVER
            run.canRetry -> Phase.RETRY
            else -> Phase.REVEAL
        })
    }

    private fun advance() = enter(if (run.advance()) Phase.DONE else Phase.AIM)

    fun proceed() {
        if (last == null) return
        when (phase) {
            Phase.RETRY -> enter(Phase.AIM)
            Phase.REVEAL -> advance()
            else -> Unit
        }
    }

    fun down(id: Long, choice: Int) {
        if (last == null || pointer != null || choice !in 0..2) return
        if (phase != Phase.AIM) return
        pointer = id
        target = choice
    }

    fun up(id: Long) {
        if (pointer != id) return
        cancel()
        fired = target
        shotAge = age
        val attempt = run.answer(run.current.choices[fired])
        clearMessage = if (attempt == Attempt.FIRST) "All clear!  +${RunEngine.HIT_POINTS}" else "All clear!"
        enter(when (attempt) {
            Attempt.FIRST -> Phase.HIT
            Attempt.RETRY, Attempt.REVEAL -> Phase.MISS
            Attempt.CORRECTED -> Phase.CORRECTED
        })
    }
}
