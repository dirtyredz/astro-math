package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.math.Op
import com.dirtyredz.astromath.math.Problem
import org.junit.Assert.*
import org.junit.Test

class CockpitEngineTest {
    private val engine = CockpitEngine(RunEngine(List(6) {
        Problem(3, Op.ADD, 4, listOf(8, 7, 5))
    })).apply { resume(0) }

    @Test fun perfectPatrol() = with(engine) {
        repeat(6) {
            down(1, 1)
            up(1)
            tick(elapsed + 650)
            down(2, 0)
            up(2)
            tick(elapsed + 1200)
            assertEquals(Phase.EVADED, phase)
            tick(elapsed + 620)
        }
        assertEquals(Phase.DONE, phase)
        assertEquals(72, run.score)
        assertEquals(12, run.bonus)
    }

    @Test fun retryThenRevealOrCorrect() = with(engine) {
        for (lane in listOf(0, 1)) {
            down(1, 0)
            up(1)
            assertEquals(Phase.RETRY, phase)
            proceed()
            down(2, lane)
            up(2)
            if (lane == 0) {
                assertEquals(Phase.REVEAL, phase)
                proceed()
            } else {
                assertEquals(Phase.CORRECTED, phase)
                tick(900)
            }
        }
        assertEquals(2, run.index)
        assertEquals(0, run.score)
    }

    @Test fun boundaryAndStaleGestures() = with(engine) {
        tick(900000)
        down(1, 0)
        cancel()
        up(1)
        down(2, 0)
        cancel()
        down(2, 1)
        down(3, 2)
        up(3)
        assertEquals(Phase.AIM, phase)
        up(2)
        up(2)
        tick(901849)
        assertEquals(Phase.DODGE, phase)
        pause()
        tick(990000)
        resume(990000)
        tick(990001)
        down(4, 2)
        assertEquals(Phase.IMPACT, phase)
        tick(990621)
        up(4)
        assertEquals(Phase.AIM, phase)
        assertEquals(10, run.score)
    }

    @Test fun dodgeCannotFireOrReturnToDanger() = with(engine) {
        down(1, 1)
        up(1)
        tick(650)
        down(2, 2)
        up(2)
        down(3, 1)
        up(3)
        assertEquals(2, lane)
        assertEquals(1, fired)
        assertEquals(Phase.DODGE, phase)
        assertEquals(10, run.score)
        down(4, 0)
        tick(2500)
        up(4)
        assertEquals(Phase.AIM, phase)
    }

    @Test fun targetsFollowProjectionAndHaveRoomForFingerPads() {
        for (width in listOf(240f, 320f, 412f, 768f)) {
            val height = width * 1.8f
            for (age in listOf(0L, 1000L, 3000L)) for (reduced in listOf(false, true)) {
                for (i in 0..2) {
                    val p = project(i, age, reduced)
                    for (dx in listOf(-28f, 28f)) for (dy in listOf(-28f, 28f)) {
                        assertEquals(i, targetAt(p.x * width / 412 + dx, p.y * height / 915 + dy,
                            width, height, age, reduced))
                    }
                }
                assertNull(targetAt(width / 2, height * .9f, width, height, age, reduced))
            }
        }
        assertEquals(0, dodgeLane(.2f, .45f))
        assertEquals(2, dodgeLane(.8f, .95f))
        assertNull(dodgeLane(.9f, .05f))
    }

    @Test fun stableProjection() {
        for (age in listOf(0L, 1000L, 2000L, 999999L)) {
            val pods = (0..2).map { project(it, age, false) }
            assertTrue(pods.zipWithNext().all { (a, b) -> b.x - a.x > 80 })
            assertEquals(project(0, 0, true), project(0, age, true))
        }
    }
}
