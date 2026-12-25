package com.dirtyredz.astromath.cockpit

import kotlin.math.sin

data class Pod(val x: Float, val y: Float, val scale: Float)

fun project(lane: Int, age: Long, reduced: Boolean): Pod {
    val progress = if (reduced) 1f else age.coerceIn(0, 2000) / 2000f
    val depth = 1f / (1.35f - .35f * progress)
    val hover = if (reduced) 0f else sin(age / 480f + lane) * 5f
    return Pod(206 + (lane - 1) * 117 * depth, 375 + (1 - lane) * 58 * depth + hover,
        depth * (if (lane == 1) 1f else .82f))
}

fun laneAt(fraction: Float) = (fraction * 3).toInt().coerceIn(0, 2)
