package com.dirtyredz.astromath.cockpit

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
    LaunchedEffect(flight) {
        while (true) withFrameNanos { vm.update() }
    }
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Illustration(Modifier.fillMaxSize()) {
            vm.frame
            flightView(flight, vm.cadet)
        }
        Control(348, 20, 56, 58, "Pause", vm::pause)
        if (phase == Phase.RETRY || phase == Phase.REVEAL) {
            Control(22, 839, 368, 75, if (phase == Phase.RETRY) "Try again" else "Continue") {
                vm.update { proceed() }
            }
        } else if (phase != Phase.DONE) {
            val question = flight.run.current
            Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth().fillMaxHeight(.188f)
                .semantics {
                    contentDescription = if (phase == Phase.DODGE) "Dodge lane ${flight.fired + 1}"
                        else "${question.prompt}. Steer and release. ${question.choices.joinToString()}"
                }.pointerInput(flight) {
                    awaitEachGesture {
                        val first = awaitFirstDown()
                        val id = first.id.value
                        val width = size.width.toFloat()
                        first.consume()
                        vm.update { down(id, first.position.x / width) }
                        try {
                            while (true) {
                                val event = awaitPointerEvent()
                                val change = event.changes.firstOrNull { it.id == first.id } ?: break
                                if (change.isConsumed) break
                                change.consume()
                                vm.update {
                                    move(id, change.position.x / width)
                                    if (!change.pressed) up(id)
                                }
                                if (!change.pressed) break
                            }
                        } finally {
                            flight.cancel()
                        }
                    }
                })
        }
    }
}
