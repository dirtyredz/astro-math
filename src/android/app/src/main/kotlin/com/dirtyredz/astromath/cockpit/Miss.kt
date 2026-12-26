package com.dirtyredz.astromath.cockpit

internal const val PASS_MS = 1000L
internal const val STILL_MISS_MS = 900L
private const val REACH_MS = 450L
private const val CONSOLE_LIP_Y = 655f

internal data class Bolt(val x: Float, val y: Float, val tailX: Float, val tailY: Float)

internal class Miss(private val age: Long, private val reduced: Boolean) {
    val travel: Float get() {
        if (reduced) return 0f
        val progress = ((age - PASS_MS).toFloat() / (Phase.MISS.duration - PASS_MS)).coerceIn(0f, 1f)
        return progress * progress
    }

    fun bolt(rock: Asteroid): Bolt? {
        if (age >= (if (reduced) STILL_MISS_MS else PASS_MS)) return null
        // Pass on the inboard side so even an outer target leaves room for the streak.
        val side = if (rock.x > MUZZLE_X) -1 else 1
        val dx = rock.x + side * (rock.radius + 28f) - MUZZLE_X
        val dy = rock.y - CONSOLE_LIP_Y
        val end = 1f + 130f / -dy
        val progress = if (reduced) 1f else (age.toFloat() / REACH_MS).coerceAtMost(1f)
        val head = end * (.2f + .8f * progress)
        return Bolt(MUZZLE_X + dx * head, CONSOLE_LIP_Y + dy * head, MUZZLE_X, CONSOLE_LIP_Y)
    }
}
