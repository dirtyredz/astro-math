package com.dirtyredz.astromath.players

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.session.GameViewModel
import com.dirtyredz.astromath.session.Screen

@Composable
fun PlayerEditor(vm: GameViewModel) {
    val edit = vm.screen == Screen.EDIT
    val existing = if (edit) vm.player else null
    var name by rememberSaveable { mutableStateOf(existing?.nickname.orEmpty()) }
    var picture by rememberSaveable { mutableStateOf(existing?.picture ?: Picture.BOLT) }
    var picking by rememberSaveable { mutableStateOf(false) }
    if (picking) {
        BackHandler { picking = false }
        PicturePicker(picture, { picking = false }) {
            picture = it
            picking = false
        }
        return
    }
    val focus = remember { FocusRequester() }
    LaunchedEffect(focus) { focus.requestFocus() }
    val title = if (edit) "Edit pilot" else "Add pilot"
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val unit = maxWidth / 412f
        val height = maxHeight.value / unit.value
        val y = maxOf(0f, (height - 468) / 2)
        Illustration(Modifier.fillMaxSize(), height) { sky() }
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
            BoxWithConstraints(Modifier.fillMaxWidth().height(unit * (y + 444))) {
                Illustration(Modifier.fillMaxSize().semantics { contentDescription = title }, y + 444) {
                    label("Math Hyperdrive", 206f, y + 30, 17f, MINT, outline = true)
                    label(title, 206f, y + 68, 32f, GOLD, outline = true)
                    panel(y + 104, 112f)
                    badge(picture, 86f, y + 160, 1.38f)
                    label("Nickname", 27f, y + 249, 18f, SOFT, align = android.graphics.Paint.Align.LEFT)
                }
                PilotButton(y + 130, "Change picture", 150f, 219f, description = "Change picture, ${picture.title}") {
                    picking = true
                }
                val shape = RoundedCornerShape(unit * 16)
                val font = with(LocalDensity.current) { (unit * 27).toSp() }
                BasicTextField(
                    value = name,
                    onValueChange = { if (it.codePointCount(0, it.length) <= 16) name = it },
                    modifier = place(24f, y + 271, 364f, 66f).focusRequester(focus)
                        .background(Color(INK), shape).border(3.dp, Color(MINT), shape)
                        .padding(horizontal = unit * 20).semantics { contentDescription = "Nickname" },
                    textStyle = TextStyle(color = Color(ICE), fontSize = font, fontWeight = FontWeight.Black),
                    cursorBrush = SolidColor(Color(MINT)),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Done),
                    decorationBox = { input -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.CenterStart) { input() } },
                )
                PilotButton(y + 366, "Cancel", 24f, 138f, action = vm::back)
                PilotButton(y + 366, if (edit) "Save" else title, 175f, 213f, primary = true, enabled = name.isNotBlank()) {
                    vm.savePilot(existing?.copy(nickname = name.trim(), picture = picture) ?: Player(name.trim(), picture))
                }
            }
        }
    }
}

@Composable
private fun PicturePicker(initial: Picture, cancel: () -> Unit, save: (Picture) -> Unit) {
    var choice by rememberSaveable { mutableStateOf(initial) }
    PilotSheet("Pick a picture") { y ->
        Illustration(place(0f, y + 60, 412f, 48f), 48f) {
            label("Look for it beside your name.", 206f, 24f, 18f, outline = true)
        }
        Picture.entries.forEachIndexed { index, picture ->
            val active = picture == choice
            Illustration(place(32f + 120 * (index % 3), y + 132 + 158 * (index / 3), 108f, 140f)
                .semantics { contentDescription = picture.title; selected = active }
                .clickable(role = Role.RadioButton) { choice = picture }, 140f, 108f) {
                box(0f, 0f, 108f, 140f, 20f, GLASS, if (active) MINT else STEEL, 3f, INK)
                badge(picture, 54f, 58f, 1.25f)
                label(picture.title, 54f, 114f, 18f)
                if (active) {
                    dot(93f, 16f, 14f, MINT)
                    path("M86 16l5 5 9 -10", INK, 3f)
                }
            }
        }
        PilotButton(y + 466, "Use ${choice.title}", primary = true) { save(choice) }
        PilotButton(y + 542, "Cancel", action = cancel)
    }
}
