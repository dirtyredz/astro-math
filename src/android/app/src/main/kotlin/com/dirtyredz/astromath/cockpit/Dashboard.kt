package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.hub.helmet
import com.dirtyredz.astromath.hub.skinColors
import com.dirtyredz.astromath.players.Cadet
import kotlin.math.sin

private fun Art.glove(p: Cadet) {
    path("M8 186L77 104L136 143L118 190Z", SOFT)
    path("M36 150L53 131L122 171L116 189Z", BLUE)
    path("M53 128L82 91L127 93L147 139L122 168Z", MINT)
    path("M53 128L82 91L127 93L147 139L122 168Z", INK, 5f)
    box(74f, 81f, 63f, 64f, 21f, ICE, INK, 4f, SOFT)
    repeat(3) { box(87f + it * 17, 71f + it * 2, 20f, 36f, 10f, ICE, INK, 3f, SOFT) }
    val thumb = "M111 109Q135 87 147 96Q160 110 133 126L126 139"
    path(thumb, ICE)
    path(thumb, INK, 4f)
    path("M85 116l16 10M81 124l15 9", BLUE, 3f)
    dot(78f, 148f, 9f, INK)
    dot(78f, 148f, 7f, skinColors[p.skin])
}

fun Art.dashboard(f: CockpitEngine, p: Cadet) = group(0f, 665f) {
    val warning = f.phase == Phase.DODGE
    val help = f.phase == Phase.RETRY || f.phase == Phase.REVEAL
    val hint = f.run.index == 0 && f.phase == Phase.AIM && f.age < 3000 && !p.reduced
    val steering = (f.lane - 1) * 32f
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
    val shield = when {
        f.phase == Phase.IMPACT -> 0
        warning && f.lane == f.fired -> 6 - (f.age / 200).toInt()
        else -> 6
    }
    gauge(61f, "SHIELD", shield, if (warning && f.lane == f.fired) HOT else MINT)
    gauge(351f, "ENERGY", f.run.index + when (f.phase) {
        Phase.AIM, Phase.RETRY -> 0
        else -> 1
    }, GOLD)
    dot(206f, 173f, 80f, INK)
    dot(206f, 173f, 61f, MINT, 3f)
    group(steering, 0f, angle = steering / 10) {
        box(185f, 112f, 42f, 80f, 9f, ICE, INK, 5f, SOFT)
        box(73f, 89f, 266f, 38f, 15f, INK, STEEL, 4f)
        box(158f, 81f, 96f, 69f, 19f, GLASS, INK, 5f, INK)
        dot(206f, 115f, 26f, HOT)
        dot(206f, 111f, 20f, ORANGE)
        path("M206 99l12 17h-24Z", ICE)
        mirror { group(0f, 11f) { glove(p) } }
    }
    box(-3f, 180f, 418f, 79f, 5f, INK, STEEL, 4f)
    box(23f, 191f, 366f, 47f, 18f, if (help) GOLD else MINT, ICE, 2f, if (help) 0xffff991a.toInt() else BLUE)
    val title = when (f.phase) {
        Phase.RETRY -> "Try again ↻"
        Phase.REVEAL -> "Continue ▶"
        Phase.DODGE -> "Steer to a clear lane"
        Phase.HIT -> "Get ready to dodge!"
        Phase.AIM -> "Drag to aim  •  Release to fire"
        else -> "Sum Patrol"
    }
    label(title, 206f, 214f, 19f, INK)
    if (hint) dot(206 + sin(f.age / 350f) * 148, 190f, 8f, ICE)
    group(360f, -52f, .68f, 9f) { sidekickSlot() }
    group(52f, -52f, .8f) { helmet(p) }
}
