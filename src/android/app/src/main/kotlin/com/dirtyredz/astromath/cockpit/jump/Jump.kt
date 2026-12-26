package com.dirtyredz.astromath.cockpit.jump

import com.dirtyredz.astromath.cockpit.CockpitEngine
import com.dirtyredz.astromath.cockpit.Phase
import kotlin.math.PI
import kotlin.math.sin

internal const val STATIC_HOLD = 360L

@JvmInline
internal value class Jump(val ms: Long) {
    private fun ramp(start: Int, end: Int) =
        ((ms - start).toFloat() / (end - start)).coerceIn(0f, 1f)

    val clear get() = ramp(0, 400)
    val blast get() = 1f - ramp(0, 210)
    val shards get() = 1f - ramp(140, 400)
    val warp get() = ramp(180, 800)
    val power get() = sin(PI * warp).toFloat().coerceIn(0f, 1f)
    val incoming get() = ms >= 740
    val exit get() = ramp(600, 740)
    val enter get() = ramp(740, 880)
    val wave get() = ramp(880, Phase.JUMP.duration.toInt())
}

internal fun CockpitEngine.jump(reduced: Boolean) =
    Jump(if (phase == Phase.JUMP && !reduced) age else 0L)
