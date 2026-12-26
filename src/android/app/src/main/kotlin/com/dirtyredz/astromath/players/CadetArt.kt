package com.dirtyredz.astromath.players

import com.dirtyredz.astromath.cockpit.*

val skinColors = intArrayOf(0xffffd5b0.toInt(), 0xffee9863.toInt(), 0xffad6041.toInt(), 0xff673826.toInt(),
    0xfff9c59d.toInt(), 0xffcc8050.toInt(), 0xff85462e.toInt(), 0xff402326.toInt())
val hairColors = intArrayOf(INK, 0xff773820.toInt(), GOLD, 0xffa34cdd.toInt(),
    0xff91421e.toInt(), 0xffea7235.toInt(), 0xfff4f8ff.toInt(), 0xffff518f.toInt())

fun Art.helmet(p: Cadet) {
    box(-36f, -7f, 72f, 26f, 8f, STEEL, INK)
    box(-31f, -31f, 62f, 62f, 31f, ICE, INK, 3f, SOFT)
    path("M-9 -30L-7 -21H7L9 -30", HOT)
    box(-27f, -20f, 54f, 41f, 18f, INK, BLUE, 2f)
    face(p)
    path("M-18 -15l-6 7", MINT, 3f)
    box(-8f, 23f, 16f, 4f, 2f, BLUE)
}

fun Art.face(p: Cadet) {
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
        2 -> path("M-22 1Q-22 -12 -6 -13L-9 -18L4 -13L12 -17L11 -13Q22 -12 22 2L15 -7H-14Z", hair)
        3 -> Unit
        4 -> {
            dot(-16f, -10f, 7f, hair)
            dot(16f, -10f, 7f, hair)
            path("M-22 0Q-22 -18 0 -18Q22 -18 22 0Q7 -3 0 -11Q-7 -3 -22 0", hair)
            path("M-19 -6l5 -3M19 -6l-5 -3", GOLD, 2f)
        }
        5 -> path("M-21 10L-24 11Q-26 -18 0 -18Q26 -18 24 11L21 10L17 -5H5L3 -10L2 -5H-17Z", hair)
    }
    expression(p.eyes)
    path("M-6 8H6Q1 19 -6 8", INK)
    path("M-3 10h6", ICE, 1.5f)
}

fun Art.expression(eyes: Int) {
    for (x in listOf(-9f, 9f)) group(x, 2f) {
        when {
            eyes == 5 -> path("M0 3.5L-3 -0.1C-5 -3 -1 -5 0 -2C1 -5 5 -3 3 -0.1Z", INK)
            eyes == 4 -> path("M-3 0h6", INK, 2f)
            eyes == 3 -> path(if (x < 0) "M-2 -3L2 0L-2 3" else "M2 -3L-2 0L2 3", INK, 2f)
            eyes == 2 || eyes == 1 && x > 0 -> path("M-3 1Q0 -4 3 1", INK, 2f)
            else -> box(-2f, -3f, 4f, 6f, 2f, INK)
        }
    }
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
