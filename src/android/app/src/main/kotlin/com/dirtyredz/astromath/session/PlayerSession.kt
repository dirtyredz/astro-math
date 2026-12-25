package com.dirtyredz.astromath.session

import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.players.Player

fun displayBest(points: Int) =
    points.coerceAtMost(RunEngine.MAX_SCORE) / RunEngine.HIT_POINTS * RunEngine.HIT_POINTS

data class PlayerSession(
    val active: Player,
    val pilots: List<Player>,
    val records: Map<String, Int>,
) {
    fun displayName(player: Player): String {
        val matching = pilots.filter { it.nickname == player.nickname && it.picture == player.picture }
        if (matching.size < 2) return player.nickname
        return "${player.nickname} #${matching.indexOfFirst { it.id == player.id } + 1}"
    }

    fun best(player: Player): Int? = records[player.id]?.let(::displayBest)

    fun completed(result: CommittedRun): PlayerSession {
        require(result.receipt.launch.player == active)
        return copy(records = records + (active.id to result.best))
    }
}
