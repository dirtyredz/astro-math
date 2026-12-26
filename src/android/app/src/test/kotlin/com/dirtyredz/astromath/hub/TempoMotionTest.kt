package com.dirtyredz.astromath.hub

import org.junit.Assert.*
import org.junit.Test

class TempoMotionTest {
    @Test fun bobAndBlinkRepeatEveryFourSeconds() {
        val pose = TempoMotion(false)
        pose.advance(1000)
        assertEquals(1f, pose.bob, .001f)
        pose.advance(920)
        assertFalse(pose.blink)
        pose.advance(80)
        assertTrue(pose.blink)
        pose.advance(80)
        assertFalse(pose.blink)
        pose.advance(920)
        assertEquals(-1f, pose.bob, .001f)
        pose.advance(3000)
        assertTrue(pose.blink)
    }

    @Test fun tapOverridesBlinkWithoutResettingTheLoop() {
        val pose = TempoMotion(false)
        pose.advance(1820)
        pose.tap()
        pose.advance(180)
        assertFalse(pose.blink)
        assertTrue(pose.hearts)
        assertEquals(1f, pose.hop, .001f)
        pose.advance(360)
        assertEquals(-.22f, pose.hop, .001f)
        pose.tap()
        pose.advance(719)
        assertTrue(pose.hearts)
        pose.advance(1)
        assertFalse(pose.hearts)
        assertTrue(pose.bob < 0f)
    }

    @Test fun motionOffOnlySwapsEyes() {
        val pose = TempoMotion(true)
        pose.advance(2000)
        assertFalse(pose.blink)
        pose.tap()
        pose.advance(180)
        assertTrue(pose.hearts)
        assertEquals(0f, pose.bob, 0f)
        assertEquals(0f, pose.hop, 0f)
        assertEquals(0f, pose.sparks, 0f)
        pose.advance(540)
        assertFalse(pose.hearts)
    }
}
