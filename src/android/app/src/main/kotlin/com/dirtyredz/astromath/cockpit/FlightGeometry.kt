package com.dirtyredz.astromath.cockpit

import kotlin.math.sin

data class Pod(val x: Float, val y: Float, val scale: Float)

fun project(lane: Int, age: Long, reduced: Boolean): Pod {
    val progress = if (reduced) 1f else age.coerceIn(0, 2000) / 2000f
    val depth = 1f / (1.35f - .35f * progress)
    val hover = if (reduced) 0f else sin(age / 480f + lane) * 5f
    return Pod(206 + (lane - 1) * (85 + 32 * depth), 375 + (1 - lane) * 58 * depth + hover,
        depth * (if (lane == 1) 1f else .82f))
}

fun targetAt(x: Float, y: Float, width: Float, height: Float, age: Long, reduced: Boolean): Int? {
    for (lane in 0..2) {
        val pod = project(lane, age, reduced)
        val dx = kotlin.math.abs(x - pod.x * width / 412)
        val dy = kotlin.math.abs(y - pod.y * height / 915)
        if (dx <= maxOf(29f, 51 * pod.scale * width / 412) &&
            dy <= maxOf(29f, 42 * pod.scale * height / 915)) return lane
    }
    return null
}

fun dodgeLane(x: Float, y: Float): Int? = when {
    y !in .12f..1f || x !in 0f..1f -> null
    x < 147.5f / 412 -> 0
    x < 264.5f / 412 -> 1
    else -> 2
}
