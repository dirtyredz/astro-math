package com.dirtyredz.astromath.hub

import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.players.Cadet

val skinColors = intArrayOf(0xffffd5b0.toInt(), 0xffee9863.toInt(), 0xffad6041.toInt(), 0xff673826.toInt())
val hairColors = intArrayOf(INK, 0xff773820.toInt(), GOLD, 0xffa34cdd.toInt())

fun Art.helmet(p: Cadet) {
    box(-36f, -7f, 72f, 26f, 8f, STEEL, INK)
    box(-31f, -31f, 62f, 62f, 31f, ICE, INK, 3f, SOFT)
    path("M-9 -30L-7 -21H7L9 -30", HOT)
    box(-27f, -20f, 54f, 41f, 18f, INK, BLUE, 2f)
    box(-22f, -15f, 44f, 32f, 15f, skinColors[p.skin])
    val hair = hairColors[p.hair]
    when (p.style) {
        0 -> path("M-22 2Q-22 -17 0 -17Q19 -17 22 -5Q0 -2 -9 -10Q-16 1 -22 2Z", hair)
        1 -> repeat(6) { i ->
            val y = when (i) {
                0, 5 -> -7f
                1, 4 -> -11f
                else -> -12f
            }
            dot(-17.5f + i * 7, y, 6f, hair)
        }
        else -> path("M-22 1Q-22 -12 -6 -13L-9 -18L4 -13L12 -17L11 -13Q22 -12 22 2L15 -7H-14Z", hair)
    }
    for (x in listOf(-9f, 9f)) group(x, 2f) {
        if (p.hearts) {
            path("M0 3.5L-3 -0.1C-5 -3 -1 -5 0 -2C1 -5 5 -3 3 -0.1Z", INK)
        } else {
            box(-2f, -3f, 4f, 6f, 2f, INK)
        }
    }
    path("M-6 8H6Q1 19 -6 8", INK)
    path("M-3 10h6", ICE, 1.5f)
    path("M-18 -15l-6 7", MINT, 3f)
    box(-8f, 23f, 16f, 4f, 2f, BLUE)
}

fun Art.jet(p: Cadet) {
    for (sign in listOf(-1f, 1f)) group(0f, 0f) {
        c.scale(sign, 1f)
        path("M28 30L35 104L42 30Z", MINT)
        path("M31 30L35 78L39 30Z", ICE)
        path("M11 9L52 -7L67 24L37 17L20 27Z", BLUE)
        path("M49 1L62 20L50 16Z", ICE)
        box(26f, 3f, 17f, 31f, 6f, GOLD, INK, 3f, ORANGE)
    }
    path("M-10 32L0 99L10 32Z", MINT)
    dot(0f, -4f, 35f, MINT)
    group(0f, -9f, .86f) { helmet(p) }
    path("M-32 9L-10 18H10L32 9L22 32L0 42L-22 32Z", SOFT)
    path("M-16 23L0 28L16 23L0 37Z", BLUE)
    dot(0f, 27f, 5f, MINT)
}

fun Art.station(s: Station, p: Cadet) {
    when (s) {
        Station.PATROL -> group(206f, 286f) { pod(7, true) }
        Station.MOON -> {
            group(-12f, 9f, .32f) { rock() }
            group(9f, -8f, .52f, 24f) { helmet(p) }
        }
        Station.CATCH -> {
            group(0f, -10f, .35f) { jet(p) }
            dot(0f, 10f, 6f, GOLD)
            path("M-19 15Q0 35 19 15Z", MINT)
        }
        Station.REPAIR -> {
            dot(0f, 0f, 24f, MINT, 3f)
            label("±", 0f, -3f, 35f, GOLD)
        }
        Station.RUSH -> {
            dot(0f, 0f, 24f, ORANGE)
            dot(0f, 0f, 21f, GOLD, 5f)
            path("M0 -16L4 -4L16 0L4 4L0 16L-4 4L-16 0L-4 -4Z", ICE)
        }
    }
}

fun Art.city() {
    repeat(14) { i ->
        group(i * 31f, 720f - i * 37 % 94) {
            box(-6f, 0f, 34f, 265f, 5f, INK, STEEL, 2f)
            path("M2 0v-22", STEEL, 2f)
            dot(2f, -22f, 3f, GOLD)
            repeat(5) { box(0f, it * 13f + 11, 20f, 5f, 2f, if (it % 2 == 0) MINT else GOLD) }
        }
    }
    box(0f, 822f, 412f, 100f, 0f, INK, MINT)
}
