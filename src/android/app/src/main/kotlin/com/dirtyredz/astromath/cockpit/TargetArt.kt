package com.dirtyredz.astromath.cockpit

fun Art.pod(number: Int, locked: Boolean, wrong: Boolean = false) {
    val light = if (wrong) HOT else MINT
    glow(0f, 0f, 86f, if (locked) light else BLUE)
    path("M-24 -37L0 -90L24 -37Z", 0x4411fffb)
    box(-49f, -19f, 98f, 38f, 5f, GOLD, INK)
    box(-43f, -39f, 86f, 78f, 17f, GOLD, INK, 4f, ORANGE)
    box(-36f, -30f, 72f, 60f, 12f, GLASS, if (wrong) HOT else INK, 3f, INK)
    box(-9f, 31f, 18f, 6f, 2f, GOLD)
    label(number.toString(), 0f, -2f, 47f, if (wrong) HOT else ICE, 64f)
    if (locked) {
        dot(0f, 0f, 58f, INK, 6f)
        dot(0f, 0f, 58f, light, 3f)
        repeat(4) {
            group(0f, 0f, angle = it * 90f) {
                path("M0 -70V-46", INK, 8f)
                path("M0 -70V-46", light, 4f)
            }
        }
    }
    if (wrong) {
        dot(31f, -32f, 14f, HOT)
        label("×", 31f, -34f, 23f, INK)
    }
}

private val digits = listOf("75557", "26227", "71747", "71717", "55711", "74717", "74757", "71111", "75757", "75717")

fun Art.pixel(score: Int, x: Float, y: Float, scale: Float) = group(x, y, scale) {
    score.toString().padStart(4, '0').forEachIndexed { i, n ->
        digits[n.digitToInt()].forEachIndexed { row, bits ->
            repeat(3) { col ->
                if ((bits.digitToInt() and (4 shr col)) != 0)
                    c.drawRect(i * 4f + col, row.toFloat(), i * 4f + col + .94f, row + .94f, brush(GOLD))
            }
        }
    }
}
