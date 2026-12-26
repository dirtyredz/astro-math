package com.dirtyredz.astromath.cockpit

import androidx.core.graphics.ColorUtils
import com.dirtyredz.astromath.cockpit.jump.Jump

internal fun Art.dashboard(f: CockpitEngine, impact: Boolean, jump: Jump) = group(0f, 665f) {
    val help = f.phase == Phase.RETRY || f.phase == Phase.REVEAL
    path("M-6 -31L100 0L124 -17H288L312 0L418 -31V260H-6Z", GLASS)
    mirror {
        path("M-5 -23L97 8L124 -10H206", STEEL, 7f)
        path("M1 -17L80 7", MINT, 3f)
        path("M0 89L67 76L108 93L149 183H0Z", STEEL)
        repeat(3) { box(7f + 18 * it, 98f - 3 * it, 12f, 10f, 3f, if (it == 1) GOLD else MINT, INK, 2f) }
    }
    val edge = if (impact) HOT else MINT
    box(122f, 0f, 168f, 75f, 14f, GLASS, edge, 3f, INK)
    label("SUM PATROL", 206f, 16f, 13f, edge)
    equation(f, jump)
    label("SHIELDS", 61f, 26f, 14f, if (f.shield <= 1) HOT else MINT)
    box(14f, 38f, 94f, 32f, 8f, INK, STEEL, 2f)
    repeat(f.shield) { i ->
        group(32f + i * 29f, 54f) {
            path("M0 -12L11 -8L10 1Q9 8 0 13Q-9 8 -10 1L-11 -8Z", MINT)
            path("M0 -8L7 -5L6 1Q5 5 0 9Z", BLUE)
            path("M-7 0L-7 -5L-2 -7", ICE, 2f)
        }
    }
    for (i in f.shield until CockpitEngine.MAX_SHIELDS) {
        group(32f + i * 29f, 54f) { path("M-6 -6L6 6M-6 6L6 -6", HOT, 4f) }
    }
    val energy = f.energy
    label("ENERGY", 351f, 26f, 14f, GOLD)
    box(304f, 40f, 94f, 27f, 8f, INK, STEEL, 2f)
    repeat(6) { box(309f + it * 14.3f, 45f, 12f, 17f, 3f, if (it < energy) GOLD else STEEL) }
    dot(206f, 173f, 80f, INK)
    dot(206f, 173f, 61f, MINT, 3f)
    twinHandles()
    box(-3f, 180f, 418f, 79f, 5f, INK, STEEL, 4f)
    box(23f, 191f, 366f, 47f, 18f, if (help) GOLD else MINT, ICE, 2f, if (help) 0xffff991a.toInt() else BLUE)
    val title = when (f.phase) {
        Phase.RETRY -> "Try again ↻"
        Phase.REVEAL -> "Continue ▶"
        Phase.MISS -> "Incoming!"
        Phase.AIM -> "Tap a number to fire"
        Phase.JUMP -> f.clearMessage
        else -> "Sum Patrol"
    }
    label(title, 206f, 214f, 19f, INK)
}

private fun Art.equation(f: CockpitEngine, jump: Jump) {
    // Outside the jump, progress is zero: the current question, unmoved and opaque.
    val question = if (jump.incoming) checkNotNull(f.run.next) else f.run.current
    val result = if (jump.incoming || f.phase == Phase.AIM) "?" else question.answer.toString()
    val slide = if (jump.incoming) 9 * (1 - jump.enter) else -8 * jump.exit
    val opacity = if (jump.incoming) 1 - (1 - jump.enter) * (1 - jump.enter) else 1 - jump.exit
    label("${question.prompt} = $result", 206f, 47 + slide, 31f,
        ColorUtils.setAlphaComponent(ICE, (255 * opacity).toInt()), 152f)
}
