package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.game.RunEngine
import kotlin.math.abs

internal const val MUZZLE_X = 206f
internal const val MUZZLE_Y = 675f

data class Asteroid(val x: Float, val y: Float, val scale: Float) {
    val radius get() = 63f * scale
}

class FlightGeometry(width: Float, height: Float) {
    private val dx = width / 412f
    private val dy = height / 915f

    fun project(choice: Int, approach: Float, reduced: Boolean): Asteroid {
        val t = if (reduced) 1f else approach.coerceIn(0f, 1f)
        val spacing = maxOf(81 + 44 * t, 59f / dx)
        val y = when (choice) {
            0 -> 328 + 69 * t
            1 -> 364 + 119 * t
            else -> 295 + 47 * t
        }
        return Asteroid(206 + (choice - 1) * spacing, y, .5f + .48f * t)
    }

    fun targetAt(x: Float, y: Float, approach: Float, reduced: Boolean): Int? {
        for (i in 0..2) {
            val rock = project(i, approach, reduced)
            if (abs(x - rock.x * dx) <= maxOf(29f, rock.radius * dx) &&
                abs(y - rock.y * dy) <= maxOf(29f, rock.radius * dy)) return i
        }
        return null
    }
}

enum class Chain { BEAM, SPLIT, CLEAR }

fun CockpitEngine.chain(): Chain? = when {
    phase != Phase.HIT && phase != Phase.CORRECTED -> null
    age * 3 < phase.duration -> Chain.BEAM
    age * 3 < phase.duration * 2 -> Chain.SPLIT
    else -> Chain.CLEAR
}

val CockpitEngine.displayScore get() =
    if (phase == Phase.HIT && chain() != Chain.CLEAR) run.score - RunEngine.HIT_POINTS else run.score

val CockpitEngine.energy get() =
    run.index +
        if (chain() == Chain.CLEAR || phase == Phase.JUMP || phase == Phase.REVEAL) 1 else 0

fun fragmentTarget(fired: Int, branch: Int) = (fired + branch + 1) % 3
