package com.dirtyredz.astromath.audio

import kotlin.math.PI
import kotlin.math.sin

const val RATE = 22050

enum class Cue(vararg val pitches: Int) {
    START(98, 147, 196), BOLT(1400, 870, 520), MISS(392, 330),
    WARNING(260, 0, 260), KNOCK(125, 72), CLEAR(587, 880),
    COMPLETE(392, 494, 659, 784, 0, 988, 1175, 1175);

    fun samples(): ShortArray {
        val step = when (this) {
            BOLT -> RATE / 24
            START -> RATE / 5
            else -> RATE / 9
        }
        return ShortArray(step * pitches.size) { i ->
            val t = (i % step).toDouble() / step
            val angle = 2 * PI * pitches[i / step] * t * step / RATE
            val wave = when (this) {
                BOLT, KNOCK -> sin(angle * (1.3 - .5 * t))
                START -> sin(angle) + .4 * sin(angle * 1.02)
                else -> sin(angle) + .25 * sin(angle * 3)
            }
            (wave * 8500 * minOf(1.0, t * 24) * (1 - t)).toInt().toShort()
        }
    }
}
