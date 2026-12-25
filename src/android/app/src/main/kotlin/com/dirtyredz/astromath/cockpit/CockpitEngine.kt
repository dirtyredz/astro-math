package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.game.Attempt
import com.dirtyredz.astromath.game.RunEngine

enum class Phase(val duration: Long = Long.MAX_VALUE) {
    AIM, HIT(650), DODGE(1200), EVADED(620), IMPACT(620),
    RETRY, REVEAL, CORRECTED(900), DONE
}

class CockpitEngine(val run: RunEngine) {
    var phase = Phase.AIM
        private set
    var lane = 1
        private set
    var fired = 1
        private set
    var approachAge = 0L
        private set
    var elapsed = 0L
        private set
    private var since = 0L
    val age get() = elapsed - since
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
        if (next == Phase.AIM) lane = 1
    }

    fun tick(now: Long) {
        val previous = last ?: return
        if (now < previous) return
        last = now
        elapsed += now - previous
        while (age >= phase.duration) {
            val next = when (phase) {
                Phase.HIT -> Phase.DODGE
                Phase.DODGE -> if (lane != fired) Phase.EVADED else Phase.IMPACT
                Phase.EVADED, Phase.IMPACT, Phase.CORRECTED ->
                    if (run.advance(phase == Phase.EVADED)) Phase.DONE else Phase.AIM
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
        if (phase != Phase.AIM && phase != Phase.DODGE) return
        pointer = id
        target = choice
    }

    fun up(id: Long) {
        if (pointer != id) return
        cancel()
        if (phase == Phase.DODGE) {
            if (target != fired) lane = target
            return
        }
        lane = target
        fired = lane
        approachAge = age
        enter(when (run.answer(run.current.choices[lane])) {
            Attempt.FIRST -> Phase.HIT
            Attempt.RETRY -> Phase.RETRY
            Attempt.REVEAL -> Phase.REVEAL
            Attempt.CORRECTED -> Phase.CORRECTED
        })
    }
}
