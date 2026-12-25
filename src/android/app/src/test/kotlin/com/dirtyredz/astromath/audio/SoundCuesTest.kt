package com.dirtyredz.astromath.audio

import org.junit.Assert.*
import org.junit.Test

class SoundCuesTest {
    @Test fun effectsAreShortAndDistinct() {
        val sounds = Cue.entries.map { it.samples() }
        assertTrue(sounds.all { it.size < RATE && it.any { value -> value > 0 } })
        assertEquals(sounds.size, sounds.map { it.contentHashCode() }.distinct().size)
    }
}
