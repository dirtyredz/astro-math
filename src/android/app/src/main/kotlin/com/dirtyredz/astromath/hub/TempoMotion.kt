package com.dirtyredz.astromath.hub

import kotlin.math.PI
import kotlin.math.sin

internal class TempoMotion(private val reduced: Boolean) {
    private var loop = 0L
    var tapAge = 720L
        private set

    fun tap() { tapAge = 0 }

    fun advance(delta: Long) {
        if (!reduced) loop = (loop + delta) % 4000
        tapAge = minOf(tapAge + delta, 720L)
    }

    private val phase get() = loop * PI / 2000
    val bob get() = sin(phase).toFloat()
    val drift get() = sin(2 * phase).toFloat()
    val hearts get() = tapAge < 720
    val blink get() = !hearts && loop in 1921L..2079L
    val hop get() = if (reduced || !hearts) 0f else
        sin(PI * tapAge / 360).toFloat() * (if (tapAge < 360) 1f else .22f)
    val sparks get() = if (reduced || !hearts) 0f else sin(PI * tapAge / 720).toFloat()
}
