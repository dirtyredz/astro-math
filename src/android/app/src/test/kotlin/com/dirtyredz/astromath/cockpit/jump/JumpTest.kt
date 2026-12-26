package com.dirtyredz.astromath.cockpit.jump

import org.junit.Assert.*
import org.junit.Test

class JumpTest {
    @Test fun debrisTunnelPromptAndWaveFollowStoryboard() {
        assertEquals(1f, Jump(0).blast, 0f)
        assertEquals(0f, Jump(210).blast, 0f)
        assertEquals(1f, Jump(140).shards, 0f)
        assertEquals(0f, Jump(400).shards, 0f)
        assertEquals(0f, Jump(180).power, 0f)
        assertEquals(1f, Jump(490).power, .001f)
        assertEquals(0f, Jump(800).power, .001f)
        assertEquals(0f, Jump(600).exit, 0f)
        assertFalse(Jump(739).incoming)
        assertTrue(Jump(740).incoming)
        assertEquals(1f, Jump(740).exit, 0f)
        assertEquals(0f, Jump(740).enter, 0f)
        assertEquals(1f, Jump(880).enter, 0f)
        assertEquals(0f, Jump(880).wave, 0f)
        assertEquals(.5f, Jump(990).wave, 0f)
        assertEquals(1f, Jump(1100).wave, 0f)
    }
}
