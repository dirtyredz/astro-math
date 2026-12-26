package com.dirtyredz.astromath.cockpit.jump

import com.dirtyredz.astromath.cockpit.Art
import com.dirtyredz.astromath.cockpit.BLUE
import com.dirtyredz.astromath.cockpit.CockpitEngine
import com.dirtyredz.astromath.cockpit.FlightGeometry
import com.dirtyredz.astromath.cockpit.ICE
import com.dirtyredz.astromath.cockpit.MINT
import com.dirtyredz.astromath.cockpit.equation
import com.dirtyredz.astromath.cockpit.explosion
import com.dirtyredz.astromath.cockpit.numbered
import com.dirtyredz.astromath.cockpit.rock

private const val CENTER = 339f
private val streaks = intArrayOf(MINT, ICE, 0xff958aff.toInt(), 0xff67bcff.toInt())

private inline fun Art.fade(alpha: Float, draw: () -> Unit) {
    if (alpha <= 0f) return
    if (alpha < 1f) c.saveLayerAlpha(0f, 0f, 412f, 650f, (255 * alpha).toInt())
    draw()
    if (alpha < 1f) c.restore()
}

internal fun Art.jumpTunnel(jump: Jump) {
    if (jump.ms !in 181L..799L) return
    val expansion = jump.warp * jump.warp
    fade(jump.power) {
        group(206f, CENTER, .45f + 1.2f * expansion) {
            glow(0f, 0f, 136f, BLUE)
            repeat(56) { i ->
                val distance = 34f + i * 73 % 153
                c.save()
                c.rotate(i * 137.5f)
                c.translate(0f, -distance)
                c.scale(1f, distance * .84f)
                path("M0 0L-1.7 -1H1.7Z", streaks[i % 4])
                c.restore()
            }
        }
        group(206f, CENTER, .1f + 2.8f * expansion) {
            dot(0f, 0f, 94f, 0x8852ffeb.toInt(), 3f)
            dot(0f, 0f, 88f, 0x88ffffff.toInt(), 1f)
        }
    }
}

internal fun Art.jumpField(f: CockpitEngine, view: FlightGeometry, jump: Jump) {
    val clear = jump.clear
    fade(jump.blast) {
        repeat(3) { i ->
            explosion(view.project(i, f.approach, false), .78f + clear, i * 20 + 10 * clear)
        }
    }
    fade(jump.shards) {
        repeat(3) { i ->
            val pos = view.project(i, f.approach, false)
            repeat(7) { j ->
                c.save()
                c.translate(pos.x, pos.y)
                c.rotate(j * 51f + i * 20)
                group(38 + 86 * clear, 0f, .12f + j % 3 * .055f, 240 * clear + j * 47) { rock() }
                c.restore()
            }
        }
    }
    val wave = jump.wave
    fade(wave) {
        val choices = checkNotNull(f.run.next).choices
        group(206f, CENTER - 18 * (1 - wave), .65f + .35f * wave) {
            c.translate(-206f, -CENTER)
            repeat(3) { i ->
                numbered(view.project(i, 0f, false), choices[i], i * 55f - 25)
            }
        }
    }
}

internal fun Art.jumpPrompt(f: CockpitEngine, jump: Jump) {
    val question = if (jump.incoming) checkNotNull(f.run.next) else f.run.current
    val offset = if (jump.incoming) 9 * (1 - jump.enter) else -8 * jump.exit
    val opacity = if (jump.incoming) 1 - (1 - jump.enter) * (1 - jump.enter) else 1 - jump.exit
    equation(question, solved = !jump.incoming, slide = offset, opacity = opacity)
}
