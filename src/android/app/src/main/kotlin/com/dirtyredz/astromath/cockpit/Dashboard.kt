package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.hub.helmet
import com.dirtyredz.astromath.players.Cadet

fun Art.dashboard(f: CockpitEngine, p: Cadet) = group(0f, 665f) {
    val help = f.phase == Phase.RETRY || f.phase == Phase.REVEAL
    path("M-6 -31L100 0L124 -17H288L312 0L418 -31V260H-6Z", GLASS)
    mirror {
        path("M-5 -23L97 8L124 -10H206", STEEL, 7f)
        path("M1 -17L80 7", MINT, 3f)
        path("M0 89L67 76L108 93L149 183H0Z", STEEL)
        repeat(3) { box(7f + 18 * it, 98f - 3 * it, 12f, 10f, 3f, if (it == 1) GOLD else MINT, INK, 2f) }
    }
    box(122f, 0f, 168f, 75f, 14f, INK, STEEL)
    label("S C O R E", 206f, 13f, 13f, SOFT)
    pixel(f.run.score, 146f, 25f, 8f)
    fun gauge(x: Float, name: String, count: Int, color: Int) {
        label(name, x, 26f, 14f, color)
        box(x - 47, 40f, 94f, 27f, 8f, INK, STEEL, 2f)
        repeat(6) { box(x - 42 + it * 14.3f, 45f, 12f, 17f, 3f, if (it < count) color else STEEL) }
    }
    gauge(61f, "SHIELD", f.shield, if (f.shield < 6 || f.phase == Phase.MISS) HOT else MINT)
    gauge(351f, "ENERGY", f.run.index + when (f.phase) {
        Phase.AIM, Phase.MISS, Phase.RETRY -> 0
        else -> 1
    }, GOLD)
    dot(206f, 173f, 80f, INK)
    dot(206f, 173f, 61f, MINT, 3f)
    twinHandles()
    box(-3f, 180f, 418f, 79f, 5f, INK, STEEL, 4f)
    box(23f, 191f, 366f, 47f, 18f, if (help) GOLD else MINT, ICE, 2f, if (help) 0xffff991a.toInt() else BLUE)
    val title = when (f.phase) {
        Phase.RETRY -> "Try again ↻"
        Phase.REVEAL -> "Continue ▶"
        Phase.MISS -> "Shield up!"
        Phase.AIM -> "Tap a number to fire"
        else -> "Sum Patrol"
    }
    label(title, 206f, 214f, 19f, INK)
    group(360f, -52f, .68f, 9f) { sidekickSlot() }
    group(52f, -52f, .8f) { helmet(p) }
}
