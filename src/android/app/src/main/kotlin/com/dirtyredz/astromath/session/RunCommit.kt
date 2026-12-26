package com.dirtyredz.astromath.session

import com.dirtyredz.astromath.players.Player
import java.util.UUID

data class PatrolLaunch(val player: Player, val id: String = UUID.randomUUID().toString()) {
    val grade = player.cadet.grade
    val activity = ACTIVITY
    val mission = MISSION
    val rules = RULES

    companion object {
        const val ACTIVITY = "sum-patrol"
        const val MISSION = "six"
        const val RULES = 1
    }
}

data class RunCommit(val launch: PatrolLaunch, val score: Int)
data class CommittedRun(val receipt: RunCommit, val best: Int, val improved: Boolean)
