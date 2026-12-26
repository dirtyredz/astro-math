package com.dirtyredz.astromath.cockpit

import kotlin.math.atan2
import kotlin.math.hypot

private const val TRAIL_SPAN = 221f

// Preserve the original 134 units per 25 seconds across wave and shot boundaries.
internal fun CockpitEngine.trailOffset() = (elapsed * 134.0 / 25_000 % TRAIL_SPAN).toFloat()

fun Art.trails(offset: Float) {
    repeat(46) { i ->
        val distance = 55 + (i * 73 + offset) % TRAIL_SPAN
        group(206f, 280f, angle = i * 137.5f) {
            c.drawLine(0f, -distance, 0f, -distance * 1.15f,
                brush(if (i % 3 == 0) 0xaf52ffeb.toInt() else 0x80b9ceff.toInt(), 1.5f))
        }
    }
}

internal fun Art.numbered(pos: Asteroid, number: Int, angle: Float) = group(pos.x, pos.y) {
    glow(0f, 0f, pos.radius * 1.55f, MINT)
    dot(0f, 0f, pos.radius, INK)
    dot(0f, 0f, pos.radius, MINT, 2.5f)
    group(0f, 0f, pos.scale, angle) { rock() }

    val text = number.toString()
    val paint = brush(INK, 7f)
    paint.textSize = 25 + pos.scale * 22
    val width = paint.measureText(text)
    val limit = pos.radius * 1.68f
    if (width > limit) paint.textSize *= limit / width
    val baseline = -(paint.ascent() + paint.descent()) / 2
    c.drawText(text, 0f, baseline, paint)
    c.drawText(text, 0f, baseline, brush(ICE))
}

private fun Art.streak(x: Float, y: Float, fromX: Float = MUZZLE_X, fromY: Float = MUZZLE_Y) {
    c.drawLine(fromX, fromY, x, y, brush(MINT, 10f))
    c.drawLine(fromX, fromY, x, y, brush(ICE, 4f))
}

private fun Art.beam(to: Asteroid) {
    val y = to.y + to.scale * 44
    streak(to.x, y)
    group(to.x, y, to.scale) {
        path("M0 0L-23 -18L-20 -34L-52 -52M0 0L26 -23L22 -38L52 -60", GOLD, 4f)
        group(0f, 0f, .44f) { burst() }
        dot(0f, 0f, 12f, ICE)
    }
}

private fun Art.fragments(from: Asteroid, to: Asteroid, travel: Float) {
    val dx = to.x - from.x
    val dy = to.y - from.y
    val angle = atan2(dy, dx) * 180f / Math.PI.toFloat()
    group(from.x, from.y, angle = angle) {
        group((hypot(dx, dy) - to.radius * .78f) * travel, 0f, to.scale) {
            path("M-62 0L0 -13V13Z", 0x99ff993d.toInt())
            path("M-48 0H0M-37 -12L-15 -10M-29 13L-15 10", GOLD, 3f)
            group(-35f, 9f, .13f, 35f) { rock() }
            group(-21f, -15f, .17f, 75f) { rock() }
            group(0f, 0f, .32f, 15f) { rock() }
        }
    }
}

internal fun Art.explosion(pos: Asteroid, size: Float, angle: Float) =
    group(pos.x, pos.y, size, angle) {
        glow(0f, 0f, 103f, MINT)
        group(0f, 0f, .86f) { burst() }
        repeat(7) { j ->
            group(0f, 0f, angle = j * 51f) {
                group(0f, -55f - j * 7 % 24, .11f + j % 3 * .055f, j * 70f) { rock() }
            }
        }
        val flash = "M-48 3L-19 -12L-28 -37L-4 -25L16 -49L18 -21L43 -15L24 4L43 31L11 21L-10 46L-17 20L-43 25L-26 8Z"
        path(flash, ORANGE)
        path(flash, GOLD, 4f)
        dot(0f, 0f, 18f, ICE)
    }

fun Art.asteroids(f: CockpitEngine, view: FlightGeometry, reduced: Boolean, chain: Chain?) {
    val t = if (reduced) 1f else f.approach
    fun position(i: Int) = view.project(i, t, reduced)
    for (i in 0..2) {
        if (chain == Chain.CLEAR || (chain == Chain.SPLIT && i == f.fired)) continue
        numbered(position(i), f.run.current.choices[i], i * 55 - 25 + 18 * t)
    }
    if (chain == null) return
    val source = position(f.fired)
    if (chain == Chain.BEAM) {
        beam(source)
        return
    }
    val progress = if (reduced) 1f else f.age * 3f / f.phase.duration - (if (chain == Chain.SPLIT) 1 else 2)
    repeat(2) { branch ->
        val i = fragmentTarget(f.fired, branch)
        val dest = position(i)
        fragments(source, dest, if (chain == Chain.CLEAR) 1f else progress)
        if (chain == Chain.CLEAR) explosion(dest, dest.scale * (.72f + .36f * progress), i * 20f)
    }
    if (chain == Chain.SPLIT) explosion(source, .55f, 0f)
}

internal fun Art.missedShot(bolt: Bolt) {
    streak(bolt.x, bolt.y, bolt.tailX, bolt.tailY)
    glow(bolt.x, bolt.y, 26f, MINT)
    dot(bolt.x, bolt.y, 7f, ICE)
}

internal fun Art.shieldHit(f: CockpitEngine, view: FlightGeometry, reduced: Boolean): Bolt? {
    val miss = if (f.phase == Phase.MISS) Miss(f.age, reduced) else null
    val impact = miss == null
    val start = view.project(f.fired, f.approach, reduced)
    val travel = miss?.travel ?: 1f
    val pos = Asteroid(start.x + (206 - start.x) * travel, start.y + (417 - start.y) * travel,
        start.scale + (1.48f - start.scale) * travel)
    val angle = f.fired * 55 - 25 + 18 * (if (reduced) 1f else f.approach)
    val arc = "M35 553Q206 464 377 553"
    if (impact) {
        glow(206f, 464f, 172f, HOT)
        group(206f, 505f, 1.28f) { burst() }
    }
    numbered(pos, f.run.current.choices[f.fired], angle + (-26 - angle) * travel)
    if (impact) {
        path(arc + "V620Q206 540 35 620Z", 0x41ff5064)
        path(arc, HOT, 18f)
        path(arc, GOLD, 8f)
        path(arc, ICE, 3f)
        path("M206 510L184 535L189 544L163 560M206 510L227 527L223 537L243 549", ICE, 4f)
        group(206f, 508f, .57f) { burst() }
    }
    return miss?.bolt(start)
}
