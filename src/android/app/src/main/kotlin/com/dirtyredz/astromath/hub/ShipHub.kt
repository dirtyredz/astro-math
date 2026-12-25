package com.dirtyredz.astromath.hub

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.dirtyredz.astromath.Control
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.session.GameViewModel

@Composable
fun ShipHub(vm: GameViewModel) {
    val p = vm.cadet
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Illustration(Modifier.fillMaxSize()) {
            sky()
            canopy()
            group(96f, 272f, .4f) { rock() }
            station(Station.PATROL, p)
            group(321f, 309f, .75f, 10f) { sidekickSlot() }
            box(16f, 24f, 380f, 66f, 18f, GLASS, STEEL, 3f, INK)
            group(55f, 57f, .77f) { helmet(p) }
            label("Cadet  ▾", 133f, 56f, 19f)
            label("SHIP HUB", 324f, 56f, 19f, MINT)
            label("MATH HYPERDRIVE", 206f, 128f, 27f, ICE)
            vm.best?.let {
                box(114f, 157f, 184f, 39f, 15f, INK, GOLD, 2f)
                label("BEST  $it / ${RunEngine.MAX_SCORE}", 206f, 176f, 18f, GOLD)
            }
            box(55f, 384f, 302f, 54f, 22f, INK, MINT, 2f)
            label("${p.level}   •   Customize", 206f, 410f, 18f, MINT)
            path("M0 455L106 494H306L412 455V915H0Z", GLASS)
            mirror {
                path("M0 465L106 505", MINT, 3f)
                repeat(4) { box(9f + it * 17, 495f + it * 5, 11f, 10f, 2f, if (it % 2 == 0) GOLD else MINT, INK, 2f) }
            }
            box(81f, 485f, 250f, 99f, 21f, INK, MINT)
            label("SUM PATROL", 206f, 508f, 30f, GOLD)
            val skill = listOf("Addition to 5", "Sums to 10", "Sums to 20", "2, 5 & 10 times", "Times & divide", "Mixed facts")
            label("Cockpit  •  ${skill[p.grade]}", 206f, 537f, 16f)
            button(558f, "PLAY ▶", true)
            Station.entries.filterNot { it.playable }.forEachIndexed { i, s ->
                group(110f + i % 2 * 192, 635f + i / 2 * 139) {
                    path("M-87 111L-79 15L-61 0H61L79 15L87 111L75 125H-75Z", STEEL)
                    path("M-87 111L-79 15L-61 0H61L79 15L87 111L75 125H-75Z", INK, 4f)
                    box(-74f, 11f, 148f, 87f, 14f, GLASS, INK, 3f, INK)
                    group(0f, 39f) { station(s, p) }
                    label(s.title, 0f, 80f, 17f, ICE, 138f)
                    box(-70f, 101f, 140f, 19f, 7f, INK)
                    label("COMING SOON", 0f, 110f, 12f, SOFT)
                }
            }
        }
        Control(16, 24, 380, 66, "Customize cadet", vm::locker)
        Control(55, 384, 302, 54, "Change ${p.level} and customize", vm::locker)
        Control(130, 204, 152, 160, "Start Sum Patrol", vm::start)
        Control(40, 480, 332, 140, "Play Sum Patrol", vm::start)
    }
}
