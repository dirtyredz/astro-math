package com.dirtyredz.astromath.cockpit

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.dirtyredz.astromath.Control
import com.dirtyredz.astromath.session.GameViewModel

@Composable
fun CockpitScreen(vm: GameViewModel) {
    val flight = vm.flight
    val phase = vm.phase
    if (vm.foreground) LaunchedEffect(flight) {
        while (true) withFrameNanos { vm.update() }
    }
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val geometry = remember(maxWidth, maxHeight) { FlightGeometry(maxWidth.value, maxHeight.value) }
        Illustration(Modifier.fillMaxSize().pointerInput(flight, geometry) {
            awaitEachGesture {
                val first = awaitFirstDown(requireUnconsumed = false)
                if (first.isConsumed) return@awaitEachGesture
                val id = first.id.value
                val start = first.position
                val x = start.x / density
                val y = start.y / density
                if (flight.phase != Phase.AIM) return@awaitEachGesture
                val choice = geometry.targetAt(x, y, flight.approach, vm.settings.reduced)
                    ?: return@awaitEachGesture
                first.consume()
                flight.down(id, choice)
                try {
                    while (true) {
                        val change = awaitPointerEvent().changes.firstOrNull { it.id == first.id } ?: break
                        if (change.isConsumed || (change.position - start).getDistance() > viewConfiguration.touchSlop) break
                        change.consume()
                        if (!change.pressed) {
                            vm.update { up(id) }
                            break
                        }
                    }
                } finally {
                    flight.cancel()
                }
            }
        }.semantics {
            if (flight.phase == Phase.AIM) {
                val question = flight.run.current
                contentDescription = "${question.prompt}. Tap a numbered asteroid within " +
                    "${flight.deadline / 1000} seconds. ${question.choices.joinToString()}"
            } else if (flight.phase == Phase.GAME_OVER) {
                contentDescription = "Shields down! Restarting Sum Patrol."
            } else if (flight.phase == Phase.MISS) {
                contentDescription = "${flight.missMessage}. Asteroid incoming!"
            } else if (flight.phase == Phase.RETRY || flight.phase == Phase.REVEAL) {
                contentDescription = "Shield hit! ${flight.missMessage}"
            } else if (flight.phase != Phase.DONE) {
                contentDescription = "All clear! ${flight.run.current.prompt} = ${flight.run.current.answer}"
            }
        }) {
            vm.frame
            flightView(flight, vm.settings.reduced, geometry, vm.player)
            if (flight.phase == Phase.MISS) vm.missDrawn()
        }
        Control(348, 20, 56, 58, "Pause", vm::pause)
        if (phase == Phase.RETRY || phase == Phase.REVEAL) {
            Control(22, 839, 368, 75, if (phase == Phase.RETRY) "Try again" else "Continue") {
                vm.update { proceed() }
            }
        }
    }
}
