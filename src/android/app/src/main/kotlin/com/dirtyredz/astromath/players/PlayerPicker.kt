package com.dirtyredz.astromath.players

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.*
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.session.GameViewModel
import com.dirtyredz.astromath.session.Screen

fun mission(cadet: Cadet) = "Sum Patrol  ·  ${cadet.level}  ·  ${RunEngine.QUESTION_COUNT} questions"

@Composable
fun PlayerPicker(vm: GameViewModel, bests: Boolean) {
    val session = vm.session
    val pilots = if (bests) session.pilots.sortedByDescending { session.best(it) }
        else session.pilots.sortedByDescending { it.id == session.active.id }
    val title = if (bests) "Device bests" else "Recent pilots"
    val hint = if (bests) mission(session.active.cadet) else "Tap a picture to switch or Fly to start."
    PilotSheet(title, "$title. $hint") { y ->
        Illustration(place(0f, y + 54, 412f, 48f), 48f) {
            label(hint, 206f, 25f, 16f, outline = true)
        }
        val unit = maxWidth / 412f
        LazyColumn(place(0f, y + if (bests) 124f else 120f, 412f, 316f),
            verticalArrangement = Arrangement.spacedBy(unit * 18)) {
            items(pilots, key = { it.id }) { pilot ->
                val active = pilot.id == session.active.id
                val name = session.displayName(pilot)
                val score = session.best(pilot)
                val tag = when {
                    bests -> if (score == null) "—" else "$score / ${RunEngine.MAX_SCORE}"
                    active -> "✓ Active"
                    else -> ""
                }
                val detail = pilot.picture.title + when {
                    !bests -> " · ${pilot.cadet.level}"
                    active -> " · You"
                    else -> ""
                }
                BoxWithConstraints(Modifier.fillMaxWidth().height(unit * 90)) {
                    Illustration(Modifier.fillMaxSize(), 90f) { identity(pilot.picture, name, detail, tag, active) }
                    val row = place(22f, 0f, if (active || bests) 368f else 234f, 90f)
                        .semantics { contentDescription = "$name, $detail, $tag"; selected = active }
                    Box(if (bests) row else row.clickable(role = Role.Button) { vm.select(pilot, false) })
                    if (!active && !bests) {
                        PilotButton(16f, "Fly ▶", 262f, 112f, on = true, description = "Fly as $name, ${pilot.picture.title}") {
                            vm.select(pilot, true)
                        }
                    }
                }
            }
        }
        if (bests) {
            Illustration(place(56f, y + 458, 300f, 44f), 44f, 300f) {
                box(0f, 0f, 300f, 44f, 18f, INK)
                label("Best score for each pilot", 150f, 22f, 18f)
            }
        } else {
            PilotButton(y + 463, "+  Add pilot", primary = true) { vm.navigate(Screen.ADD) }
        }
        PilotButton(y + 542, "Back to hub", action = vm::hub)
    }
}
