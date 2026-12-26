package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.cockpit.jump.jump
import com.dirtyredz.astromath.cockpit.jump.jumpField
import com.dirtyredz.astromath.cockpit.jump.jumpTunnel
import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.learning.correction
import com.dirtyredz.astromath.players.Player
import com.dirtyredz.astromath.players.helmet

fun Art.flightView(f: CockpitEngine, reduced: Boolean, view: FlightGeometry, player: Player) {
    val phase = f.phase
    if (phase == Phase.DONE) return
    val chain = f.chain()
    val finalBurst = chain == Chain.CLEAR
    var bolt: Bolt? = null
    val impact = phase == Phase.RETRY || phase == Phase.REVEAL || phase == Phase.GAME_OVER

    sky(if (reduced) 0L else f.elapsed)
    val jump = f.jump(reduced)
    if (!reduced) {
        trails(f.trailOffset())
        if (phase == Phase.JUMP) jumpTunnel(jump)
    }
    canopy()
    box(12f, 25f, 222f, 68f, 21f, GLASS, MINT, 3f, INK)
    label("SCORE", 54f, 58f, 15f, SOFT)
    pixel(f.displayScore, 93f, 39f, 8f)
    box(244f, 25f, 94f, 58f, 14f, INK, MINT, 2f)
    label("SUM PATROL", 291f, 41f, 13f, MINT, 84f)
    val wave = f.run.index + if (jump.incoming) 2 else 1
    label("$wave / ${RunEngine.QUESTION_COUNT}", 291f, 65f, 22f)
    box(350f, 25f, 48f, 48f, 15f, INK, SOFT, 2f)
    path("M368 41v16M380 41v16", ICE, 5f)
    when (phase) {
        Phase.AIM, Phase.HIT, Phase.CORRECTED -> asteroids(f, view, reduced, chain)
        Phase.JUMP -> if (!reduced) jumpField(f, view, jump)
        Phase.MISS -> bolt = shieldHit(f, view, reduced)
        Phase.RETRY, Phase.REVEAL -> {
            if (f.age < 500) {
                shieldHit(f, view, reduced)
            } else {
                correction(f.run.current, f.run.wrong, phase == Phase.REVEAL,
                    if (reduced) 1f else ((f.age - 500) / 630f).coerceAtMost(1f))
            }
        }
        Phase.GAME_OVER -> {
            if (f.age < 500) shieldHit(f, view, reduced)
            box(45f, 245f, 322f, 124f, 22f, INK, HOT, 4f)
            label("Shields down!", 206f, 287f, 38f, GOLD, 292f)
            label("Restarting Sum Patrol", 206f, 335f, 22f, ICE)
        }
        Phase.DONE -> return
    }
    group(355f, 602f, .84f, -9f) { sidekickSlot() }
    if (finalBurst || impact) {
        val message = if (impact) "Shield hit!  −1" else f.clearMessage
        box(91f, 593f, 230f, 41f, 15f, INK, if (impact) HOT else MINT, 2f)
        label(message, 206f, 613f, 21f, if (impact) GOLD else ICE, 214f)
        group(54f, 606f, .88f) { helmet(player.cadet) }
    } else if (bolt == null) {
        box(25f, 566f, 185f, 75f, 24f, GLASS, STEEL, 2f, INK)
        group(67f, 603f, .88f) { helmet(player.cadet) }
        label(player.nickname, 147f, 603f, 21f, MINT, 100f)
    }
    dashboard(f, impact, jump)
    if (bolt != null) missedShot(bolt)
}
