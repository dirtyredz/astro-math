package com.dirtyredz.astromath.hub

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.players.*
import com.dirtyredz.astromath.session.GameViewModel
import com.dirtyredz.astromath.session.Screen

@Composable
fun ShipHub(vm: GameViewModel) {
    val player = vm.player
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val height = maxHeight.value * 412f / maxWidth.value
        val deck = height - 328
        Illustration(Modifier.fillMaxSize(), height) {
            sky()
            canopy()
            label("Math Hyperdrive", 206f, 40f, 30f, GOLD, outline = true)
            group(206f, (deck + 138) / 2, if (height < 800) 1f else 1.18f) {
                glow(0f, 0f, 120f, BLUE)
                group(-108f, -20f, .39f, 17f) { rock() }
                group(0f, 0f, 2.16f) { helmet(player.cadet) }
                group(121f, 30f, .92f, 9f) { sidekickSlot() }
                group(-88f, 43f, 1.2f) { path("M0 -10L2 -2L8 0L2 2L0 10L-2 2L-8 0L-2 -2Z", ICE) }
            }
            group(0f, deck) {
                path("M0 -35L86 0H326L412 -35V330H0Z", GLASS)
                box(0f, 10f, 412f, 320f, 0f, GLASS, bottom = INK)
                path("M0 -26L86 9H326L412 -26", STEEL, 6f)
                path("M128 9H284", MINT, 4f)
                label("SUM PATROL", 206f, 53f, 32f, outline = true)
                label("Tap the answer on a space rock!", 206f, 92f, 17f, SOFT, outline = true)
            }
        }
        ActivePilot(76f, player, vm.session.displayName(player), "Switch ›", player.cadet.level) { vm.navigate(Screen.PILOTS) }
        PilotButton(deck + 129, "PLAY  ▶", primary = true, description = "Play Sum Patrol", action = vm::start)
        PilotButton(deck + 211, "Locker", 24f, 176f) { vm.navigate(Screen.LOCKER) }
        PilotButton(deck + 211, "Device bests", 212f, 176f) { vm.navigate(Screen.BESTS) }
    }
}
