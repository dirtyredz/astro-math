package com.dirtyredz.astromath.results

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.players.*
import com.dirtyredz.astromath.session.GameViewModel
import com.dirtyredz.astromath.session.Screen
import com.dirtyredz.astromath.session.displayBest

@Composable
fun Results(vm: GameViewModel) {
    val result = vm.result
    val player = result.receipt.launch.player
    val score = "${result.receipt.score} / ${RunEngine.MAX_SCORE}"
    val best = if (result.improved) "New personal best!" else "Personal best  ${displayBest(result.best)} / ${RunEngine.MAX_SCORE}"
    val mission = mission(player.cadet)
    PilotSheet("Patrol complete!", "$mission. ${player.identity}, $score. $best") { y ->
        Illustration(place(0f, y, 412f, 428f), 428f) {
            label(mission, 206f, 81f, 17f, outline = true)
            panel(124f, 304f, MINT)
            badge(player.picture, 206f, 186f, 1.35f)
            label(vm.session.displayName(player), 206f, 256f, 25f, max = 332f)
            label(score, 206f, 317f, 56f, GOLD)
            label(best, 206f, 383f, 23f, MINT, 338f)
        }
        PilotButton(y + 466, "Play again", primary = true, action = vm::start)
        PilotButton(y + 542, "Hub", 24f, 176f, action = vm::hub)
        PilotButton(y + 542, "Device bests", 212f, 176f) { vm.navigate(Screen.BESTS) }
    }
}
