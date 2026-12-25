package com.dirtyredz.astromath.audio

import org.junit.Assert.*
import org.junit.Test

class SoundCuesTest {
    @Test fun loopHasQuietSeamAndHeadroomForEffects() {
        val loop = patrolMusic()
        assertEquals(0, loop.first().toInt())
        assertEquals(0, loop.last().toInt())
        val peak = loop.maxOf { kotlin.math.abs(it.toInt()) }
        assertTrue(peak in 1000..3200)
        for (cue in Cue.entries) {
            assertTrue(cue.samples().maxOf { kotlin.math.abs(it.toInt()) } > peak * 2)
        }
    }

    @Test fun effectsAreShortAndDistinct() {
        val sounds = Cue.entries.map { it.samples() }
        assertTrue(sounds.all { it.size < RATE && it.any { value -> value > 0 } })
        assertEquals(sounds.size, sounds.map { it.contentHashCode() }.distinct().size)
    }
}
