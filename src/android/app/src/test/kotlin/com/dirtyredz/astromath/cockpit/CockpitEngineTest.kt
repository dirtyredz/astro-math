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
            down(1, .5f)
            up(1)
            tick(elapsed + 650)
            down(2, .1f)
            tick(elapsed + 1200)
            assertEquals(Phase.EVADED, phase)
            tick(elapsed + 620)
            up(2)
        }
        assertEquals(Phase.DONE, phase)
        assertEquals(72, run.score)
        assertEquals(12, run.bonus)
    }

    @Test fun retryThenRevealOrCorrect() = with(engine) {
        for (lane in listOf(0f, .5f)) {
            down(1, 0f)
            up(1)
            assertEquals(Phase.RETRY, phase)
            proceed()
            down(2, lane)
            up(2)
            if (lane == 0f) {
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
        down(1, 0f)
        cancel()
        up(1)
        down(2, 0f)
        move(2, .5f)
        down(3, 1f)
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
        down(4, 1f)
        assertEquals(Phase.IMPACT, phase)
        tick(990621)
        up(4)
        assertEquals(Phase.AIM, phase)
        assertEquals(10, run.score)
    }

    @Test fun stableProjection() {
        for (age in listOf(0L, 1000L, 2000L, 999999L)) {
            val pods = (0..2).map { project(it, age, false) }
            assertTrue(pods.zipWithNext().all { (a, b) -> b.x - a.x > 80 })
            assertEquals(project(0, 0, true), project(0, age, true))
        }
    }
}
