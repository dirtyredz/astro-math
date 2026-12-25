package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.game.Attempt
import com.dirtyredz.astromath.game.RunEngine

enum class Phase(val duration: Long = Long.MAX_VALUE) {
    AIM, HIT(650), MISS(1000),
    RETRY, REVEAL, CORRECTED(900), GAME_OVER(1500), DONE
}

class CockpitEngine(val run: RunEngine) {
    companion object { const val MAX_SHIELDS = 3 }

    var phase = Phase.AIM
        private set
    var fired = 1
        private set
    var approachAge = 0L
        private set
    var elapsed = 0L
        private set
    private var since = 0L
    val age get() = elapsed - since
    val missMessage get() = with(run.current) { "Missed! $prompt = $answer" }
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

    private fun enter(next: Phase, at: Long = elapsed) {
        cancel()
        phase = next
        since = at
    }

    fun tick(now: Long) {
        val previous = last ?: return
        if (now < previous) return
        last = now
        elapsed += now - previous
        while (age >= phase.duration) {
            val next = when (phase) {
                Phase.HIT, Phase.CORRECTED -> if (run.advance()) Phase.DONE else Phase.AIM
                Phase.MISS -> {
                    shield--
                    when {
                        shield == 0 -> Phase.GAME_OVER
                        run.canRetry -> Phase.RETRY
                        else -> Phase.REVEAL
                    }
                }
                Phase.GAME_OVER -> {
                    run.restart()
                    shield = MAX_SHIELDS
                    Phase.AIM
                }
                else -> return
            }
            enter(next, since + phase.duration)
        }
    }

    fun proceed() {
        if (last == null) return
        when (phase) {
            Phase.RETRY -> enter(Phase.AIM)
            Phase.REVEAL -> enter(if (run.advance()) Phase.DONE else Phase.AIM)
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
        approachAge = age
        enter(when (run.answer(run.current.choices[fired])) {
            Attempt.FIRST -> Phase.HIT
            Attempt.RETRY, Attempt.REVEAL -> Phase.MISS
            Attempt.CORRECTED -> Phase.CORRECTED
        })
    }
}
