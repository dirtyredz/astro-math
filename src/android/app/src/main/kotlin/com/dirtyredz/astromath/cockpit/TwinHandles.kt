package com.dirtyredz.astromath.cockpit

import android.graphics.LinearGradient
import android.graphics.Shader

private val shellBlue = 0xff86bcff.toInt()
private val seam = 0xff477cca.toInt()
private val night = 0xff0a1234.toInt()

private fun shade(top: Float, bottom: Float, from: Int, to: Int) =
    LinearGradient(0f, top, 0f, bottom, from, to, Shader.TileMode.CLAMP)

// Fixed in local coordinates so both grips reuse the same shaders.
private val sleeve = shade(32f, 159f, ICE, shellBlue)
private val cuff = shade(28f, 78f, MINT, BLUE)
private val thumb = shade(5f, 46f, ICE, shellBlue)
private val glove = shade(-27f, 55f, ICE, shellBlue)
private val barrel = shade(-16f, 16f, GLASS, night)
private val band = shade(-18f, 18f, MINT, BLUE)
private val hub = shade(-34f, 34f, GLASS, night)

private fun Art.outline(data: String, color: Int, fill: Shader? = null) {
    path(data, color, shader = fill)
    path(data, INK, 4f)
}

internal fun Art.twinHandles() {
    mirror {
        outline("M112 104L168 128L151 197H115L136 142L103 131Z", STEEL)
        group(87f, 112f, angle = 12f) {
            outline("M-36 32L17 46L3 159H-104Z", ICE, sleeve)
            outline("M-60 78L-49 56L19 75L15 97Z", 0xff3c70ce.toInt())
            outline("M-53 56L-41 28L24 46L18 78Z", MINT, cuff)
            dot(-35f, 52f, 7f, GOLD)
            dot(-35f, 52f, 7f, INK, 3f)

            outline("M12 30L31 21Q40 18 42 10C45 1 60 3 60 15Q60 31 45 38Q34 44 17 46Z", ICE, thumb)
            path("M42 25q5 1 7 5", seam, 3f)

            c.drawRoundRect(-63f, -16f, 63f, 16f, 9f, 9f, brush(GLASS, shader = barrel))
            c.drawRoundRect(-63f, -16f, 63f, 16f, 9f, 9f, brush(INK, 4f))
            path("M-58 -9H58", STEEL, 4f)
            repeat(2) {
                val x = if (it == 0) -55f else 46f
                c.drawRoundRect(x, -18f, x + 9f, 18f, 4f, 4f, brush(MINT, shader = band))
                c.drawRoundRect(x, -18f, x + 9f, 18f, 4f, 4f, brush(INK, 3f))
            }

            outline(
                "M-38 32Q-43 19 -39 -5Q-36 -23 -22 -16Q-14 -32 -2 -22Q9 -35 19 -21" +
                    "Q35 -29 39 -12L38 6Q37 14 33 17Q35 30 22 43L13 55Q-19 53 -43 39Z",
                ICE, glove
            )
            path("M-22 -16Q-26 -8 -24 6M-2 -22Q-6 -13 -5 3M19 -21Q15 -14 16 3", INK, 3.5f)
            path("M33 17Q29 12 22 11", INK, 3f)
            path("M-29 22l21 6M-31 30l13 4", seam, 4f)
            path("M-34 -6l4 -2M-18 -11l7 -2M2 -14l7 -1M23 -12h8", ICE, 4f)
            path("M-35 5l5 -1M-18 2l7 -1M2 0h7M23 1l8 1", 0xff80afea.toInt(), 2.5f)
        }
    }
    group(206f, 142f) {
        c.drawCircle(0f, 0f, 34f, brush(GLASS, shader = hub))
        dot(0f, 0f, 34f, INK, 5f)
        dot(0f, 0f, 23f, INK)
        dot(0f, 0f, 23f, MINT, 3f)
        group(0f, 0f, 1.6f) { path("M0 -10L2 -2L8 0L2 2L0 10L-2 2L-8 0L-2 -2Z", ICE) }
    }
}
