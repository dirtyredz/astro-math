package com.dirtyredz.astromath.players

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dirtyredz.astromath.cockpit.*

@Composable
fun CadetSwitches(cadet: Cadet, configure: (Cadet) -> Unit) {
    SettingSwitch("Sound", !cadet.muted) { configure(cadet.copy(muted = !it)) }
    SettingSwitch("Music", cadet.music) { configure(cadet.copy(music = it)) }
    SettingSwitch("Motion", cadet.motionOn) { configure(cadet.withMotion(it)) }
}

@Composable
private fun SettingSwitch(title: String, on: Boolean, change: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().heightIn(min = 48.dp)
        .toggleable(value = on, role = Role.Switch, onValueChange = change)
        .padding(horizontal = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, Modifier.weight(1f), color = Color(ICE), fontWeight = FontWeight.Bold)
        Text(if (on) "ON" else "OFF", Modifier.padding(end = 8.dp).clearAndSetSemantics {},
            color = Color(if (on) MINT else ICE), fontWeight = FontWeight.Black)
        Switch(checked = on, onCheckedChange = null, colors = SwitchDefaults.colors(
            checkedTrackColor = Color(MINT), checkedThumbColor = Color(INK),
            uncheckedTrackColor = Color(INK), uncheckedThumbColor = Color(ICE),
            uncheckedBorderColor = Color(STEEL)))
    }
}
