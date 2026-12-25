package com.dirtyredz.astromath.learning

import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.math.*

fun Art.correction(p: Problem, wrong: Int?, reveal: Boolean, progress: Float) {
    box(29f, 219f, 354f, 268f, 24f, GLASS, GOLD, 3f, INK)
    val message = if (wrong == null) "Time’s up!" else {
        val delta = kotlin.math.abs(wrong - p.answer)
        if (wrong > p.answer) "$wrong is $delta too many" else "$wrong is $delta too few"
    }
    label(message, 206f, 253f, 23f, GOLD, 322f)
    val total = when (p.op) {
        Op.ADD, Op.MUL -> p.answer
        else -> p.a
    }
    val columns = when (p.op) {
        Op.MUL -> p.b
        Op.DIV -> p.answer
        else -> minOf(20, total)
    }
    val rows = (total + columns - 1) / columns
    val dx = minOf(39f, 292f / columns)
    val dy = minOf(36f, 116f / rows)
    val radius = minOf(dx, dy) * .37f
    repeat(total) { i ->
        val x = 206 + (i % columns - (columns - 1) * .5f) * dx
        val y = 344 + (i / columns - (rows - 1) * .5f) * dy
        when (p.op) {
            Op.ADD -> {
                val shift = (1 - progress) * (if (i < p.a) -12 else 12)
                dot(x + shift, y, radius, if (i < p.a) GOLD else MINT)
            }
            Op.SUB -> {
                dot(x, y, radius, if (i < p.answer) MINT else STEEL)
                if (i >= p.answer) c.drawLine(x - radius, y + radius, x + radius, y - radius, brush(HOT, 2f))
            }
            else -> dot(x, y, radius, if ((i / columns) % 2 == 0) GOLD else MINT)
        }
    }
    val hint = when (p.op) {
        Op.ADD -> "Join ${p.a} and ${p.b}"
        Op.SUB -> "Cross out ${p.b} from ${p.a}"
        Op.MUL -> "${p.a} rows of ${p.b}"
        Op.DIV -> "Share ${p.a} into ${p.b} rows"
    }
    label(hint, 206f, 420f, 18f, SOFT)
    label("${p.prompt} = ${p.answer}", 206f, 455f, 29f)
    if (reveal) group(206f, 537f, .63f) { pod(p.answer) }
}
