package com.dirtyredz.astromath.storage

import com.dirtyredz.astromath.players.Cadet
import com.dirtyredz.astromath.players.DeviceSettings
import org.junit.Assert.assertEquals
import org.junit.Test

class CadetPreferencesTest {
    @Test fun motionOffUsesReducedMotionAndLeavesAudioAlone() {
        val pilot = DeviceSettings(muted = true)
        assertEquals(true, pilot.motionOn)
        assertEquals(pilot.copy(reduced = true), pilot.withMotion(false))
        val saved = readSettings(mapOf("reduced" to true, "muted" to true, "music" to false))
        assertEquals(false, saved.motionOn)
        assertEquals(pilot, saved.withMotion(true))
    }

    @Test fun oldEyeColorDoesNotChangeTheCadet() {
        val saved = mapOf("grade" to 4, "style" to 2, "hair" to 3, "skin" to 0,
            "emoji" to true, "muted" to true, "reduced" to true)
        val expected = Cadet(grade = 4, style = 2, hair = 3, skin = 0,
            eyes = 5)
        for (color in 0..3) {
            assertEquals(expected, readCadet(saved + ("eyes" to color)))
        }
        assertEquals(Cadet(), readCadet(mapOf("eyes" to 3, "emoji" to false)))
    }
}
