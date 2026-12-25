package com.dirtyredz.astromath.audio

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sin

// Eight bars of eighth notes. Zero leaves a rest for the answering synth.
fun patrolMusic(): ShortArray {
    val lead = intArrayOf(
        74, 0, 81, 78, 0, 76, 0, 73,
        71, 74, 0, 78, 0, 81, 83, 0,
        79, 0, 74, 0, 76, 79, 0, 83,
        81, 76, 0, 73, 0, 74, 76, 0,
        78, 0, 81, 86, 0, 85, 0, 81,
        83, 78, 0, 74, 0, 76, 78, 0,
        79, 0, 83, 81, 0, 79, 76, 0,
        73, 76, 0, 81, 0, 76, 73, 0,
    )
    val roots = intArrayOf(50, 47, 43, 45, 50, 47, 43, 45)
    val bass = intArrayOf(0, 12, 7, 12, 0, 7, 12, 7)
    val step = RATE * 30 / 132
    val samples = ShortArray(step * lead.size)
    fun cycles(note: Int) = 440 * 2.0.pow((note - 69) / 12.0) / RATE
    for (beat in lead.indices) {
        val low = cycles(roots[beat / 8] + bass[beat % 8])
        val high = cycles(lead[beat])
        val delayed = lead[(beat + lead.size - 3) % lead.size]
        val echo = cycles(delayed)
        for (i in 0 until step) {
            val t = i.toDouble() / (step - 1)
            val envelope = minOf(1.0, t * 40, (1 - t) * 8)
            val triangle = 1 - 4 * abs((low * i) % 1 - .5)
            val angle = 2 * PI * high * i
            val chip = if (lead[beat] == 0) 0.0 else sin(angle) + .28 * sin(3 * angle)
            val reply = if (delayed == 0) 0.0
                else sin(2 * PI * echo * i)
            val pulse = if (beat % 2 == 0) 650 * sin(2 * PI * (130 - 65 * t) * i / RATE) *
                maxOf(0.0, 1 - 4 * t) else 0.0
            samples[beat * step + i] = (envelope * (pulse + 800 * triangle +
                (920 * chip + 340 * reply) * (1 - t))).toInt().toShort()
        }
    }
    return samples
}
