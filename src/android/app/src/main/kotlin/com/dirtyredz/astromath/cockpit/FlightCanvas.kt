package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.learning.correction
import com.dirtyredz.astromath.players.Cadet
import kotlin.math.sin

fun Art.flightView(f: CockpitEngine, player: Cadet) {
    val phase = f.phase
    if (phase == Phase.DONE) return
    val reduced = player.reduced
    val time = if (reduced) 0L else f.elapsed
    val progress = f.age.toFloat() / phase.duration
    val bank = if (phase == Phase.EVADED && !reduced)
        (f.fired - f.lane) * 4 * sin(progress * 3.14159f) else 0f
    group(206f, 375f, 1f + kotlin.math.abs(bank) * .02f, bank) {
        group(-206f, -375f) {
            sky(time)
            group(123f, 181f, .21f, time / 60f) { rock() }
            group(87f, 273f, .36f, -time / 50f) { rock() }
            group(277f, 509f, .27f, time / 45f) { rock() }
            val depth = if (reduced) .85f else (time % 7200) / 7200f
            group(221 + 164 * depth, 395 + 210 * depth, .12f + depth * .37f, time / 20f) { rock() }
        }
    }
    canopy()
    val p = f.run.current
    val solved = phase != Phase.AIM && phase != Phase.RETRY
    val incoming = phase == Phase.DODGE
    val prompt = if (incoming) "INCOMING!" else "${p.prompt} = ${if (solved) p.answer.toString() else "?"}"
    box(12f, 25f, 222f, 68f, 21f, GLASS, if (incoming) HOT else MINT, 3f, INK)
    label(prompt, 123f, 57f, 42f, if (incoming) GOLD else ICE, 206f)
    box(244f, 25f, 94f, 58f, 14f, INK, MINT, 2f)
    label("SUM PATROL", 291f, 41f, 13f, MINT, 84f)
    label("${f.run.index + 1} / ${RunEngine.QUESTION_COUNT}", 291f, 65f, 22f)
    box(350f, 25f, 48f, 48f, 15f, INK, SOFT, 2f)
    path("M368 41v16M380 41v16", ICE, 5f)
    val message = when (phase) {
        Phase.AIM -> null
        Phase.RETRY -> "Count the lights"
        Phase.REVEAL -> "Answer: ${p.answer}"
        Phase.HIT -> "Direct hit!"
        Phase.DODGE -> if (f.lane == f.fired) "Tap a clear lane!" else "Clear! Stay here"
        Phase.EVADED -> "Dodged!  +${RunEngine.DODGE_POINTS}"
        Phase.IMPACT -> "Shield took the hit"
        Phase.CORRECTED -> "You got it!"
        Phase.DONE -> return
    }
    when (phase) {
        Phase.AIM, Phase.HIT, Phase.CORRECTED -> {
            val hit = phase != Phase.AIM
            for (i in intArrayOf(0, 2, 1)) {
                val pos = project(i, if (hit) f.approachAge else f.age, reduced)
                if (!hit || f.fired != i) group(pos.x, pos.y, pos.scale) {
                    pod(p.choices[i], p.choices[i] == f.run.wrong)
                }
            }
            if (hit) {
                val pos = project(f.fired, f.approachAge, reduced)
                group(pos.x, pos.y) {
                    if (!reduced) burst()
                    dot(0f, 0f, 54f, INK)
                    dot(0f, 0f, 54f, GOLD, 4f)
                    label(if (phase == Phase.HIT) "+${RunEngine.HIT_POINTS}" else "✓", 0f, 0f, 36f, GOLD)
                }
                if (progress < .55f && !reduced) {
                    for (x in listOf(16f, 396f)) {
                        c.drawLine(x, 640f, pos.x, pos.y + 45, brush(MINT, 10f))
                        c.drawLine(x, 640f, pos.x, pos.y + 45, brush(ICE, 4f))
                    }
                } else if (!reduced) {
                    val travel = (progress - .55f) / .45f
                    glow(pos.x + (206 - pos.x) * travel, pos.y * (1 - travel) + 115 * travel, 27f, GOLD)
                }
            }
        }
        Phase.RETRY, Phase.REVEAL -> correction(p, checkNotNull(f.run.wrong),
            phase == Phase.REVEAL, if (reduced) 1f else (f.age / 630f).coerceAtMost(1f))
        Phase.DODGE, Phase.EVADED, Phase.IMPACT -> hazard(f, progress, reduced)
        Phase.DONE -> return
    }
    if (message != null) {
        box(91f, 593f, 230f, 41f, 15f, INK, if (incoming) HOT else MINT, 2f)
        label(message, 206f, 613f, 17f, if (incoming) GOLD else ICE, 214f)
    }
    dashboard(f, player)
}

private fun Art.hazard(f: CockpitEngine, progress: Float, reduced: Boolean) {
    val impact = f.phase == Phase.IMPACT
    val dodge = f.phase == Phase.DODGE
    val x = 89f + f.fired * 117
    if (dodge) {
        repeat(3) { lane ->
            val cx = 89f + lane * 117
            val danger = lane == f.fired
            val color = if (danger) HOT else MINT
            box(cx - 49, 487f, 98f, 55f, 13f, INK, color, if (lane == f.lane) 6f else 2f)
            label(if (danger) "!" else "✓", cx, 513f, 32f, color)
            if (danger) repeat(7) {
                c.drawLine(cx - 44 + it * 13, 470f, cx - 35 + it * 13, 457f, brush(HOT, 6f))
            }
        }
        val remaining = if (reduced) 1 - (f.age / 200) / 6f else 1 - progress
        c.drawArc(x - 76, 282f, x + 76, 434f, -90f, 360 * remaining, false, brush(GOLD, 7f))
    }
    if (impact) {
        glow(206f, 360f, 310f, HOT)
        dot(206f, 360f, 151f, MINT, 9f)
    }
    val size = when {
        reduced -> 1.14f
        dodge -> .46f + .7f * progress
        else -> 1.16f + progress
    }
    val y = if (dodge || impact || reduced) 358f else 358 + progress * 430
    group(x, y, size, if (reduced) 0f else f.elapsed / 6f) { rock() }
    if (dodge) {
        dot(x, y, 33f, INK)
        dot(x, y, 33f, HOT, 4f)
        label("!", x, y, 36f, GOLD)
    }
}
