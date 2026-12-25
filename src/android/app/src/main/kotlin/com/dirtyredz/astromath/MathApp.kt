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
import com.dirtyredz.astromath.players.CadetSwitches
import com.dirtyredz.astromath.players.Locker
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
    BackHandler(vm.screen != Screen.HUB) {
        when (vm.screen) {
            Screen.FLIGHT -> vm.pause()
            Screen.PAUSE -> vm.resume()
            Screen.SAVING -> Unit
            else -> vm.hub()
        }
    }
    BoxWithConstraints(Modifier.fillMaxSize().background(Color(INK)).safeDrawingPadding(),
        contentAlignment = Alignment.Center) {
        val width = minOf(maxWidth, maxHeight * .56f)
        val height = minOf(maxHeight, width * 2.25f)
        Box(Modifier.size(width, height)) {
            when (vm.screen) {
                Screen.HUB -> ShipHub(vm)
                Screen.LOCKER -> Locker(vm)
                Screen.FLIGHT -> CockpitScreen(vm)
                Screen.RESULTS -> Results(vm)
                else -> Menu(vm)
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
private fun Menu(vm: GameViewModel) {
    val paused = vm.screen == Screen.PAUSE
    val failed = vm.screen == Screen.FAILED
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Illustration(Modifier.fillMaxSize()) {
            sky()
            box(20f, 200f, 372f, 530f, 24f, GLASS, STEEL, 3f, INK)
            label(when {
                paused -> "Flight paused"
                failed -> "Couldn't save score"
                else -> "Saving score…"
            }, 206f, 272f, 33f, GOLD)
            if (paused) button(530f, "Resume", true)
            if (failed) button(530f, "Retry save", true)
            if (paused || failed) button(625f, if (paused) "Leave patrol" else "Leave without saving")
        }
        if (paused) {
            Column(Modifier.align(Alignment.TopCenter).offset(y = maxHeight * (302f / 915f))
                .size(maxWidth * (320f / 412f), maxHeight * (208f / 915f))
                .verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.SpaceEvenly) {
                CadetSwitches(vm.cadet, vm::configure)
            }
            Control(46, 530, 320, 58, "Resume", vm::resume)
        }
        if (failed) Control(46, 530, 320, 58, "Retry save", vm::save)
        if (paused || failed) Control(46, 625, 320, 58, "Leave patrol", vm::hub)
    }
}
