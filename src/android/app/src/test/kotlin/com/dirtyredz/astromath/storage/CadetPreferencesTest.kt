package com.dirtyredz.astromath.storage

import com.dirtyredz.astromath.players.Cadet
import org.junit.Assert.assertEquals
import org.junit.Test

class CadetPreferencesTest {
    @Test fun motionOffUsesReducedMotionAndLeavesAudioAlone() {
        val pilot = Cadet(muted = true, music = false)
        assertEquals(true, pilot.motionOn)
        assertEquals(pilot.copy(reduced = true), pilot.withMotion(false))
        val saved = readCadet(mapOf("reduced" to true, "muted" to true, "music" to false))
        assertEquals(false, saved.motionOn)
        assertEquals(pilot, saved.withMotion(true))
    }

    @Test fun musicDefaultsOnAndIsIndependentOfEffects() {
        assertEquals(true, readCadet(mapOf("muted" to true)).music)
        assertEquals(Cadet(music = false), readCadet(mapOf("music" to false)))
    }

    @Test fun oldEyeColorDoesNotChangeTheCadet() {
        val saved = mapOf("grade" to 4, "style" to 2, "hair" to 3, "skin" to 0,
            "emoji" to true, "muted" to true, "reduced" to true)
        val expected = Cadet(grade = 4, style = 2, hair = 3, skin = 0,
            hearts = true, muted = true, reduced = true)
        for (color in 0..3) {
            assertEquals(expected, readCadet(saved + ("eyes" to color)))
        }
        assertEquals(Cadet(), readCadet(mapOf("eyes" to 3, "emoji" to false)))
    }
}
