package com.dirtyredz.astromath.hub

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.core.graphics.ColorUtils
import com.dirtyredz.astromath.cockpit.*
import com.dirtyredz.astromath.players.place

@Composable
internal fun BoxWithConstraintsScope.TempoLayer(
    height: Float, center: Float, scale: Float, foreground: Boolean, reduced: Boolean,
) {
    val pose = remember(reduced) { TempoMotion(reduced) }
    var frame by remember { mutableLongStateOf(0L) }
    var reacting by remember(reduced) { mutableStateOf(false) }
    if (foreground && (!reduced || reacting)) LaunchedEffect(pose) {
        var last = withFrameMillis { it }
        while (true) {
            withFrameMillis { now ->
                pose.advance(now - last)
                last = now
                if (!reduced || !pose.hearts) frame++
                if (!pose.hearts) reacting = false
            }
        }
    }

    Illustration(Modifier.fillMaxSize().graphicsLayer {}, height) {
        frame
        group(206f, center, scale) {
            val bob = pose.bob
            group(-108 + 4 * bob, -20 - 5 * pose.drift, .39f, 17 + 7 * bob) { rock() }
            group(-88f, 43f, 1.2f) { twinkle(bob) }
            group(85f, -58f, .9f) { twinkle(-bob) }
            group(121f, 30f, .92f) { tempo(pose, bob) }
        }
    }
    val touch = 90 * .92f * scale
    Box(place(206 + 121 * scale - touch / 2, center + 30 * scale - touch / 2 - 12 * scale,
        touch, touch + 24 * scale)
        .semantics { contentDescription = "Say hello to Tempo" }
        .clickable(enabled = foreground, role = Role.Button, indication = null,
            interactionSource = remember { MutableInteractionSource() }) {
            pose.tap()
            reacting = true
            frame++
        })
}

private fun Art.twinkle(bob: Float) = group(0f, 0f, 1 + .24f * bob) {
    val color = ColorUtils.setAlphaComponent(ICE, (255 * (.74f + .26f * bob)).toInt())
    path("M0 -10L2 -2L8 0L2 2L0 10L-2 2L-8 0L-2 -2Z", color)
}

private fun Art.tempo(pose: TempoMotion, bob: Float) {
    val hop = pose.hop
    group(3 * hop, -12 * bob - 23 * hop, 1 + .08f * hop, 5 * bob - 20 * hop) {
        group(0f, 0f, angle = 9f) {
            sidekickSlot()
            if (pose.hearts || pose.blink) {
                box(-24f, -7f, 48f, 16f, 5f, INK)
                if (pose.hearts) {
                    repeat(2) { i ->
                        group(i * 26f - 13, 0f) {
                            path("M0 8L-6 2C-12 -5 -4 -10 0 -5C4 -10 12 -5 6 2Z", HOT)
                        }
                    }
                } else path("M-20 2h12M8 2h12", MINT, 4f)
            }
        }
        val sparks = pose.sparks
        if (sparks > 0f) group(0f, -pose.tapAge / 25f, .75f + pose.tapAge / 1200f) {
            c.saveLayerAlpha(-40f, -70f, 55f, -18f, (255 * sparks).toInt())
            group(8f, -45f, 1.1f) { twinkle(0f) }
            group(36f, -35f) { twinkle(0f) }
            val note = "M-22 -38v-20l14 -4v7l-10 3v14a6 5 0 1 1 -4 -5Z"
            path(note, GOLD)
            path(note, INK, 1.5f)
            c.restore()
        }
    }
}
