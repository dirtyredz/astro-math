package com.dirtyredz.astromath

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.hub.ShipHub
import com.dirtyredz.astromath.players.*
import com.dirtyredz.astromath.results.Results
import com.dirtyredz.astromath.session.*
import com.dirtyredz.astromath.storage.GameDatabase

@Composable
fun MathApp() {
    val app = LocalContext.current.applicationContext
    val vm = viewModel<GameViewModel> { GameViewModel(GameDatabase(app)) }
    LifecycleResumeEffect(vm) {
        vm.visibility(true)
        onPauseOrDispose { vm.visibility(false) }
    }
    BackHandler(vm.screen != Screen.HUB, onBack = vm::back)
    BoxWithConstraints(Modifier.fillMaxSize().background(Color(INK)).safeDrawingPadding(),
        contentAlignment = Alignment.Center) {
        val editing = vm.screen == Screen.ADD || vm.screen == Screen.EDIT
        val width = minOf(maxWidth, maxHeight * if (editing) 1f else .5625f)
        val height = minOf(maxHeight, width * 2.25f)
        Box(Modifier.size(width, height)) {
            when (vm.screen) {
                Screen.HUB -> ShipHub(vm)
                Screen.LOCKER -> Locker(vm)
                Screen.FLIGHT -> CockpitScreen(vm)
                Screen.RESULTS -> Results(vm)
                Screen.PILOTS, Screen.BESTS -> PlayerPicker(vm, vm.screen == Screen.BESTS)
                Screen.ADD, Screen.EDIT -> PlayerEditor(vm)
                Screen.CUSTOMIZE -> Customize(vm)
                Screen.PAUSE -> Pause(vm)
                else -> Pending(vm)
            }
        }
    }
}

@Composable
fun BoxWithConstraintsScope.Control(x: Int, y: Int, w: Int, h: Int, name: String,
                                   action: () -> Unit) {
    val width = maxWidth * (w / 412f)
    val height = maxHeight * (h / 915f)
    val touch = maxOf(48.dp, height)
    Box(Modifier.offset(maxWidth * (x / 412f), maxHeight * (y / 915f) - (touch - height) / 2)
        .size(maxOf(width, 48.dp), touch)
        .semantics { contentDescription = name }
        .clickable(role = Role.Button, onClick = action))
}

@Composable
private fun Pause(vm: GameViewModel) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Illustration(Modifier.fillMaxSize()) {
            sky()
            box(20f, 200f, 372f, 530f, 24f, GLASS, STEEL, 3f, INK)
            label("Flight paused", 206f, 272f, 33f, GOLD)
            button(530f, "Resume", true)
            button(625f, "Leave patrol")
        }
        Column(Modifier.align(Alignment.TopCenter).offset(y = maxHeight * (302f / 915f))
            .size(maxWidth * (320f / 412f), maxHeight * (208f / 915f))
            .verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.SpaceEvenly) {
            CadetSwitches(vm.settings, vm::configure)
        }
        Control(46, 530, 320, 58, "Resume", vm::resume)
        Control(46, 625, 320, 58, "Leave patrol", vm::hub)
    }
}

@Composable
private fun Pending(vm: GameViewModel) {
    val saving = vm.screen == Screen.SAVING || vm.screen == Screen.FAILED
    val failed = vm.screen == Screen.LOAD_FAILED || vm.screen == Screen.FAILED
    val pilot = if (saving) vm.pending.launch.player else vm.loadingPlayer
    val title = when (vm.screen) {
        Screen.SAVING -> "Saving score…"
        Screen.FAILED -> "Couldn’t save"
        Screen.LOAD_FAILED -> "Couldn’t load pilot"
        else -> "Loading pilot"
    }
    val detail = if (saving) "Sum Patrol  ·  ${vm.pending.score} points"
        else if (failed) "Try loading your pilot again." else "Getting your ship ready…"
    PilotSheet(title, "$title. ${pilot?.identity.orEmpty()}. $detail") { y ->
        Illustration(place(0f, y, 412f, 620f), 620f) {
            panel(124f, 302f, if (failed) HOT else MINT)
            if (pilot != null) {
                badge(pilot.picture, 206f, 216f, 1.85f)
                label(pilot.identity, 206f, 320f, 25f, max = 334f)
            } else {
                group(206f, 240f, 1.8f) { sidekickSlot() }
            }
            label(detail, 206f, 371f, 19f, if (saving) GOLD else MINT, 338f)
            if (failed && saving) {
                box(42f, 451f, 328f, 44f, 18f, INK)
                label("Try saving this score again.", 206f, 473f, 18f)
            } else if (!failed && pilot != null) {
                dot(206f, 529f, 77f, INK)
                dot(206f, 529f, 77f, STEEL, 2f)
                group(206f, 529f, 1.6f) { sidekickSlot() }
            }
        }
        if (failed) PilotButton(y + 524, if (saving) "Retry save" else "Retry", primary = true, action = vm::retry)
    }
}
