package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.learning.correction
import com.dirtyredz.astromath.players.Cadet

fun Art.flightView(f: CockpitEngine, player: Cadet) {
    val phase = f.phase
    if (phase == Phase.DONE) return
    val reduced = player.reduced
    val time = if (reduced) 0L else f.elapsed
    val progress = f.age.toFloat() / phase.duration
    sky(time)
    canopy()
    val p = f.run.current
    val missed = phase == Phase.MISS || phase == Phase.RETRY || phase == Phase.REVEAL || phase == Phase.GAME_OVER
    val prompt = if (phase == Phase.AIM) "${p.prompt} = ?" else "${p.prompt} = ${p.answer}"
    box(12f, 25f, 222f, 68f, 21f, GLASS, if (missed) HOT else MINT, 3f, INK)
    label(prompt, 123f, 57f, 42f, ICE, 206f)
    box(244f, 25f, 94f, 58f, 14f, INK, MINT, 2f)
    label("SUM PATROL", 291f, 41f, 13f, MINT, 84f)
    label("${f.run.index + 1} / ${RunEngine.QUESTION_COUNT}", 291f, 65f, 22f)
    box(350f, 25f, 48f, 48f, 15f, INK, SOFT, 2f)
    path("M368 41v16M380 41v16", ICE, 5f)
    val message = when (phase) {
        Phase.AIM -> null
        Phase.MISS, Phase.RETRY, Phase.REVEAL -> f.missMessage
        Phase.GAME_OVER -> null
        Phase.HIT -> "Direct hit!"
        Phase.CORRECTED -> "You got it!"
        Phase.DONE -> return
    }
    when (phase) {
        Phase.AIM, Phase.HIT, Phase.CORRECTED -> {
            val hit = phase != Phase.AIM
            for (i in intArrayOf(0, 2, 1)) {
                val pos = project(i, if (hit) f.approachAge else f.age, reduced)
                if (!hit || f.fired != i) group(pos.x, pos.y, pos.scale) {
                    pod(p.choices[i], p.choices[i] == f.run.wrong)
                }
            }
            if (hit) {
                val pos = project(f.fired, f.approachAge, reduced)
                group(pos.x, pos.y) {
                    if (!reduced) group(0f, 0f, .7f + progress * .5f, progress * 20) { burst() }
                    dot(0f, 0f, 54f, INK)
                    dot(0f, 0f, 54f, GOLD, 4f)
                    label(if (phase == Phase.HIT) "+${RunEngine.HIT_POINTS}" else "✓", 0f, 0f, 36f, GOLD)
                }
                if (progress < .55f && !reduced) {
                    for (x in listOf(16f, 396f)) {
                        c.drawLine(x, 640f, pos.x, pos.y + 45, brush(MINT, 10f))
                        c.drawLine(x, 640f, pos.x, pos.y + 45, brush(ICE, 4f))
                    }
                } else if (!reduced) {
                    val travel = (progress - .55f) / .45f
                    glow(pos.x + (206 - pos.x) * travel, pos.y * (1 - travel) + 115 * travel, 27f, GOLD)
                }
            }
        }
        Phase.GAME_OVER -> {
            box(45f, 310f, 322f, 124f, 22f, INK, HOT, 4f)
            label("Shields down!", 206f, 352f, 38f, GOLD, 292f)
            label("Restarting Sum Patrol", 206f, 400f, 22f, ICE)
        }
        Phase.MISS -> shieldHit(f, progress, reduced)
        Phase.RETRY, Phase.REVEAL -> {
            if (!reduced && f.age < 500) {
                shieldHit(f, 1f, false)
            } else {
                correction(p, checkNotNull(f.run.wrong), phase == Phase.REVEAL,
                    if (reduced) 1f else ((f.age - 500) / 630f).coerceAtMost(1f))
            }
        }
        Phase.DONE -> return
    }
    if (message != null) {
        box(91f, 593f, 230f, 41f, 15f, INK, if (missed) HOT else MINT, 2f)
        label(message, 206f, 613f, 21f, if (missed) GOLD else ICE, 214f)
    }
    dashboard(f, player)
}

private fun Art.shieldHit(f: CockpitEngine, progress: Float, reduced: Boolean) {
    val start = project(f.fired, f.approachAge, reduced)
    val travel = if (reduced) 1f else progress * progress
    val x = start.x + (206f - start.x) * travel
    val y = start.y + (450f - start.y) * travel
    val scale = start.scale + (1.45f - start.scale) * travel
    val impact = f.phase != Phase.MISS || reduced
    val color = if (impact) GOLD else MINT
    glow(206f, 512f, 160f, if (impact) HOT else BLUE)
    path("M48 557Q206 465 364 557", color, 10f)
    path("M48 557Q206 465 364 557", ICE, 3f)
    if (impact && !reduced) {
        group(206f, 512f, .4f + f.age / 550f) { burst() }
    }
    group(x, y, scale, if (reduced) 0f else progress * 65f) { asteroid() }
}

private fun Art.asteroid() {
    val rim = "M-46 -9L-32 -34L-9 -44L5 -40L17 -43L38 -26L45 -5L39 5L41 18L21 39L-3 44L-20 37L-37 33L-45 13Z"
    path(rim, STEEL)
    path("M-46 -9L-32 -34L-9 -44L5 -40L17 -43L38 -26L26 -21L17 -27L-17 -19L-32 4L-45 13Z", SOFT)
    path("M-37 33L-14 24L2 28L26 12L38 -26L45 -5L39 5L41 18L21 39L-3 44L-20 37Z", GLASS)
    path("M-32 -34L-9 -44L5 -40M-46 -9L-40 -20", ICE, 3f)
    path(rim, INK, 4f)
    crater(-15f, -8f, 13f)
    crater(15f, -17f, 7f)
    crater(9f, 14f, 9f)
    crater(-24f, 17f, 4f)
    path("M24 27L31 17L29 10M-8 34L-3 31", STEEL, 3f)
}

private fun Art.crater(x: Float, y: Float, radius: Float) {
    dot(x, y + 2f, radius, SOFT)
    dot(x, y, radius, INK)
    dot(x + radius * .16f, y + radius * .25f, radius * .68f, GLASS)
}
