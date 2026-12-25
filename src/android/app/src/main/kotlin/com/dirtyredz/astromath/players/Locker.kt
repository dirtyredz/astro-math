package com.dirtyredz.astromath.players

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.hub.*
import com.dirtyredz.astromath.session.GameViewModel

@Composable
fun Locker(vm: GameViewModel) {
    val p = vm.cadet
    Illustration(Modifier.fillMaxSize()) { sky() }
    Column(Modifier.fillMaxSize().padding(horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Illustration(Modifier.weight(.25f).fillMaxWidth(), 412f, 210f) {
            label("CADET LOCKER", 206f, 31f, 26f, GOLD)
            group(206f, 128f, 2.2f) { helmet(p) }
        }
        Column(Modifier.weight(.75f).fillMaxWidth().background(Color(INK), RoundedCornerShape(20.dp))
            .padding(8.dp).verticalScroll(rememberScrollState())) {
            Options("Grade", listOf("K", "1", "2", "3", "4", "5"), p.grade) { vm.configure(p.copy(grade = it)) }
            Options("Hair style", listOf("Sweep", "Curls", "Spikes"), p.style) { vm.configure(p.copy(style = it)) }
            Options("Hair color", listOf("Black", "Brown", "Gold", "Purple"), p.hair, hairColors) {
                vm.configure(p.copy(hair = it))
            }
            Options("Skin tone", listOf("Light", "Tan", "Brown", "Deep"), p.skin, skinColors) {
                vm.configure(p.copy(skin = it))
            }
            Options("Eye color", listOf("Brown", "Blue", "Green", "Purple"), p.eyes, eyeColors) {
                vm.configure(p.copy(eyes = it))
            }
            Options("Eyes", listOf("Classic", "Hearts ♥"), if (p.emoji) 1 else 0) { vm.configure(p.copy(emoji = it == 1)) }
            Options("Sound", listOf("On", "Muted"), if (p.muted) 1 else 0) { vm.configure(p.copy(muted = it == 1)) }
            Options("Motion", listOf("Full", "Reduced"), if (p.reduced) 1 else 0) { vm.configure(p.copy(reduced = it == 1)) }
        }
        Box(Modifier.padding(vertical = 6.dp).fillMaxWidth().height(56.dp)
            .background(Color(GOLD), RoundedCornerShape(18.dp)).clickable(role = Role.Button, onClick = vm::hub),
            contentAlignment = Alignment.Center) {
            Text("Done  •  ${p.level}", color = Color(INK), fontWeight = FontWeight.Black)
        }
    }
}

@Composable
private fun Options(title: String, names: List<String>, current: Int, colors: IntArray? = null,
                    change: (Int) -> Unit) {
    Text(title, color = Color(MINT), fontWeight = FontWeight.Bold, modifier = Modifier.padding(4.dp))
    Row {
        names.forEachIndexed { i, name ->
            val shape = RoundedCornerShape(12.dp)
            val active = i == current
            Box(Modifier.weight(1f).height(52.dp)
                .semantics { selected = active; contentDescription = "$title $name" }
                .clickable(role = Role.RadioButton) { change(i) }
                .padding(3.dp).background(Color(colors?.get(i) ?: GLASS), shape)
                .border(if (active) 3.dp else 1.dp, Color(if (active) GOLD else STEEL), shape),
                contentAlignment = Alignment.Center) {
                if (colors == null) Text(name, color = Color(ICE), fontWeight = FontWeight.Bold)
                else if (active) Text("✓", color = Color(ICE), modifier = Modifier.background(Color(INK)))
            }
        }
    }
}
