package com.dirtyredz.astromath.players

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.*
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.hub.city
import com.dirtyredz.astromath.session.GameViewModel

@Composable
fun Customize(vm: GameViewModel) {
    val pilot = vm.player
    var draft by remember(pilot) { mutableStateOf(pilot.cadet) }
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val h = maxHeight.value * 412f / maxWidth.value
        val wall = h < 800
        val panelTop = if (wall) 290f else 218f + (h - 915) * .72f
        val rowY = if (wall) listOf(344f, 415f, 486f, 557f, 628f)
            else listOf(288f, 380f, 532f, 684f, 776f).map { it + (h - 915) * (.6f + it / 1940f) }
        Illustration(Modifier.fillMaxSize().semantics { contentDescription = pilot.identity }, h) {
            sky()
            group(0f, h - 915f) { city() }
            label(pilot.identity, 206f, 33f, 32f, GOLD, 350f)
            group(206f, if (wall) 191f else (panelTop + 50) / 2,
                if (wall) 2.38f else (panelTop - 58) / 72) {
                dot(0f, 0f, 36f, 0xff111b53.toInt())
                dot(0f, 0f, 36f, MINT, 1f)
                helmet(draft)
            }
            box(12f, panelTop, 388f, h - panelTop - 88, 22f, 0xed0a1234.toInt(), STEEL, 2f)
        }
        Choices("Hair style", rowY[0], listOf(3, 0, 2, 1, 4, 5), draft.style, wall,
            { draft = draft.copy(style = it) }) { group(0f, 0f, .72f) { face(draft.copy(style = it)) } }
        Choices("Hair colour", rowY[1], listOf(0, 1, 4, 5, 2, 6, 3, 7), draft.hair, wall,
            { draft = draft.copy(hair = it) }) { swatch(hairColors[it]) }
        Choices("Skin tone", rowY[2], listOf(0, 4, 1, 5, 2, 6, 3, 7), draft.skin, wall,
            { draft = draft.copy(skin = it) }) { swatch(skinColors[it]) }
        Choices("Eye style", rowY[3], (0..5).toList(), draft.eyes, wall,
            { draft = draft.copy(eyes = it) }) {
            box(-22f, -15f, 44f, 30f, 14f, GOLD)
            group(0f, -2f, 1.28f) { expression(it) }
        }
        Choices("Grade", rowY[4], (0..5).toList(), draft.grade, wall,
            { draft = draft.copy(grade = it) }) { label(if (it == 0) "K" else "$it", 0f, 0f, 20f) }
        PilotButton(h - 72, "SAVE CADET", 46f, 320f, primary = true) { vm.savePilot(pilot.copy(cadet = draft)) }
    }
}

private fun Art.swatch(color: Int) {
    dot(0f, 0f, 15f, color)
    dot(0f, 0f, 15f, SOFT, 1.3f)
}

@Composable
private fun BoxWithConstraintsScope.Choices(title: String, y: Float, values: List<Int>, current: Int,
                                          wall: Boolean, select: (Int) -> Unit, icon: Art.(Int) -> Unit) {
    val columns = if (!wall && values.size == 8) 4 else values.size
    val step = 360f / columns
    val height = if (wall) 40f else 56f
    Illustration(place(26f, y - height / 2 - 26, 360f, 24f), 24f, 360f) {
        label(title, 0f, 12f, 16f, align = android.graphics.Paint.Align.LEFT)
    }
    values.forEachIndexed { i, value ->
        val active = value == current
        val top = y - height / 2 + (i / columns) * 60
        Illustration(place(26f + step * (i % columns), top, step, height).semantics {
            selected = active
            contentDescription = "$title " + if (title == "Grade") (if (value == 0) "K" else "$value") else "${i + 1}"
        }.clickable(role = Role.RadioButton) { select(value) }, height, step) {
            box(3f, 0f, step - 6, height, 12f, if (active) 0xff165279.toInt() else GLASS,
                if (active) MINT else STEEL, if (active) 3f else 1.5f)
            group(step / 2, height / 2) { icon(value) }
            if (active) group(step - 6, height / 2 - 16) {
                dot(0f, 0f, 8f, MINT)
                path("M-3 0l2 3 5 -6", INK, 2f)
            }
        }
    }
}
