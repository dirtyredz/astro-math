package com.dirtyredz.astromath.cockpit

internal const val MUZZLE_X = 206f
internal const val MUZZLE_Y = 675f
private const val PASS_MS = 400L

internal data class Bolt(val x: Float, val y: Float, val tailX: Float, val tailY: Float)

internal class Miss(private val age: Long, private val reduced: Boolean) {
    val travel: Float get() {
        if (reduced) return 0f
        val progress = ((age - PASS_MS).toFloat() / (Phase.MISS.duration - PASS_MS)).coerceIn(0f, 1f)
        return progress * progress
    }

    fun bolt(rock: Asteroid): Bolt? {
        if (age >= PASS_MS && !reduced) return null
        // Pass on the inboard side so even an outer target leaves room for the streak.
        val side = if (rock.x > MUZZLE_X) -1 else 1
        val dx = rock.x + side * (rock.radius + 28f) - MUZZLE_X
        val dy = rock.y - MUZZLE_Y
        val end = 1f + 130f / -dy
        val progress = age.toFloat() / PASS_MS
        val head = if (reduced) end else end * (.2f + progress).coerceAtMost(1f)
        val tail = if (reduced) 0f else end * ((progress - .25f) / .75f).coerceAtLeast(0f)
        return Bolt(MUZZLE_X + dx * head, MUZZLE_Y + dy * head,
            MUZZLE_X + dx * tail, MUZZLE_Y + dy * tail)
    }
}
