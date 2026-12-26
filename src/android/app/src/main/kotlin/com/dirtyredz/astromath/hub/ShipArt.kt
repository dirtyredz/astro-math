package com.dirtyredz.astromath.hub

import com.dirtyredz.astromath.cockpit.*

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
