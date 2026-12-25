package com.dirtyredz.astromath.results

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.dirtyredz.astromath.Control
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.hub.*
import com.dirtyredz.astromath.session.GameViewModel

@Composable
fun Results(vm: GameViewModel) {
    val run = vm.flight.run
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Illustration(Modifier.fillMaxSize().semantics {
            contentDescription = "Patrol complete. ${run.score} of ${RunEngine.MAX_SCORE}, ${run.hits} first answers correct, ${run.bonus} bonus, best ${vm.best}"
        }) {
            sky()
            city()
            group(206f, 325f) {
                burst()
                group(0f, 0f, .86f, 10f) { jet(vm.cadet) }
            }
            label("Patrol complete!", 206f, 426f, 36f)
            repeat(115) { c.drawLine(0f, it * 4f, 412f, it * 4f, brush(0x30030532, 1f)) }
            box(22f, 463f, 368f, 246f, 20f, INK, STEEL, 2f)
            label("SUM PATROL  /  ${vm.cadet.level.uppercase()}  /  BEST ${vm.best}", 206f, 488f, 15f, MINT, 338f)
            pixel(run.score, 96f, 515f, 10f)
            label("/ ${RunEngine.MAX_SCORE}", 293f, 546f, 23f, SOFT)
            label("${run.hits} / ${RunEngine.QUESTION_COUNT} first answers correct   +${run.hitPoints}", 206f, 601f, 18f)
            label("${run.dodges} dodged   +${run.bonus}    •    ${run.assisted} with help", 206f, 636f, 17f, GOLD)
            label("✓ Saved on this device  •  Offline", 206f, 679f, 16f, MINT)
            button(728f, "Replay ↻", true)
            button(809f, "Ship hub")
        }
        Control(46, 728, 320, 58, "Replay", vm::start)
        Control(46, 809, 320, 58, "Ship hub", vm::hub)
    }
}
