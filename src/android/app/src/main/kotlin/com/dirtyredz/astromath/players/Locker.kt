package com.dirtyredz.astromath.players

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.session.GameViewModel
import com.dirtyredz.astromath.session.Screen

@Composable
fun Locker(vm: GameViewModel) {
    val player = vm.player
    val settings = vm.settings
    val context = LocalContext.current
    val version = remember(context) {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName
    }
    PilotSheet("Pilot locker", "Pilot locker, version $version") { y ->
        ActivePilot(y + 76, player, vm.session.displayName(player), "Edit ›", "${player.picture.title} · ${player.cadet.level}") {
            vm.navigate(Screen.EDIT)
        }
        PilotButton(y + 184, "Grade and appearance") { vm.navigate(Screen.CUSTOMIZE) }
        PilotButton(y + 261, "Switch pilot") { vm.navigate(Screen.PILOTS) }
        Illustration(place(0f, y + 352, 412f, 150f), 150f) {
            panel(0f, 150f)
            label("For everyone on this device", 163f, 30f, 17f, SOFT, 246f)
            label("v$version", 333f, 30f, 17f, MINT, 78f)
        }
        PilotButton(y + 414, if (settings.muted) "Sound   OFF" else "Sound   ON", 40f, 158f, on = !settings.muted) {
            vm.configure(vm.settings.copy(muted = !vm.settings.muted))
        }
        PilotButton(y + 414, if (settings.motionOn) "Motion   ON" else "Motion   OFF", 214f, 158f, on = settings.motionOn) {
            vm.configure(vm.settings.withMotion(!vm.settings.motionOn))
        }
        PilotButton(y + 542, "Back to hub", primary = true, action = vm::hub)
    }
}
