package com.dirtyredz.astromath.cockpit

import com.dirtyredz.astromath.game.RunEngine
import com.dirtyredz.astromath.math.Op
import com.dirtyredz.astromath.math.Problem
import org.junit.Assert.*
import org.junit.Test

class CockpitEngineTest {
    private val engine = CockpitEngine(RunEngine(List(6) {
        Problem(3, Op.ADD, 4, listOf(8, 7, 5))
    }), 1).apply { resume(0) }

    @Test fun perfectPatrol() = with(engine) {
        repeat(6) {
            down(1, 1)
            up(1)
            assertEquals(Phase.HIT, phase)
            tick(elapsed + 650)
            assertEquals(it + 1, run.index)
            assertEquals(if (it == 5) Phase.DONE else Phase.AIM, phase)
        }
        assertEquals(60, RunEngine.MAX_SCORE)
        assertEquals(RunEngine.MAX_SCORE, run.score)
        assertEquals(0, run.assisted)
    }

    @Test fun eachImpactCostsOneShieldWithoutRecharging() = with(engine) {
        repeat(2) { miss ->
            down(1, 0)
            up(1)
            assertEquals("Missed! 3 + 4 = 7", missMessage)
            tick(elapsed + 999)
            proceed()
            assertEquals(Phase.MISS, phase)
            assertEquals(3 - miss, shield)
            tick(elapsed + 1)
            assertEquals(2 - miss, shield)
            tick(elapsed + 5000)
            assertEquals(2 - miss, shield)
            assertEquals(if (miss == 0) Phase.RETRY else Phase.REVEAL, phase)
            assertEquals(0, run.index)
            proceed()
            assertEquals(2 - miss, shield)
        }
        assertEquals(1, run.index)
        down(1, 1)
        up(1)
        tick(elapsed + 650)
        assertEquals(2, run.index)
        assertEquals(1, shield)
    }

    @Test fun thirdImpactEndsPatrolAndRestartsSameLevel() = with(engine) {
        val first = run.current
        down(1, 1)
        up(1)
        tick(650)
        repeat(3) {
            down(1, 0)
            up(1)
            tick(elapsed + if (it == 2) 3000L else 1000L)
            proceed()
        }
        assertEquals(Phase.GAME_OVER, phase)
        assertEquals(0L, age)
        assertEquals(0, shield)
        assertEquals(2, run.index)
        assertEquals(10, run.score)
        down(2, 1)
        tick(elapsed + 1499)
        assertEquals(Phase.GAME_OVER, phase)
        tick(elapsed + 1)
        up(2)
        assertEquals(Phase.AIM, phase)
        assertEquals(3, shield)
        assertEquals(0, run.index)
        assertSame(first, run.current)
        assertEquals(0, run.score)
        assertNull(run.wrong)
        down(3, 1)
        up(3)
        assertEquals(Phase.HIT, phase)
        assertEquals(10, run.score)
    }

    @Test fun correctedShotDestroysTargetWithoutPoints() = with(engine) {
        down(1, 0)
        up(1)
        tick(1000)
        proceed()
        down(2, 1)
        up(2)
        assertEquals(Phase.CORRECTED, phase)
        tick(1900)
        assertEquals(Phase.AIM, phase)
        assertEquals(1, run.index)
        assertEquals(0, run.score)
    }

    @Test fun boundaryAndStaleGestures() = with(engine) {
        tick(24_999)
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
        tick(25_648)
        assertEquals(Phase.HIT, phase)
        pause()
        tick(99_000)
        resume(990000)
        down(4, 2)
        tick(99_001)
        up(4)
        assertEquals(Phase.AIM, phase)
        assertEquals(1, run.index)
        assertEquals(10, run.score)
    }

    @Test fun expiryCancelsReleaseAndRetryHasFullTime() = with(engine) {
        for (grade in 0..5) assertEquals(25_000L, approachDuration(grade))
        tick(24_999)
        down(1, 1)
        tick(25_000)
        up(1)
        tick(25_000)
        assertEquals(Phase.RETRY, phase)
        assertEquals(2, shield)
        assertNull(run.wrong)
        assertEquals("Time’s up! 3 + 4 = 7", missMessage)
        proceed()
        up(1)
        tick(49_999)
        assertEquals(Phase.AIM, phase)
        down(2, 1)
        up(2)
        assertEquals(Phase.CORRECTED, phase)
        assertEquals(0, run.score)
        tick(100_000)
        assertEquals(Phase.AIM, phase)
        assertEquals(0L, age)
        assertEquals(2, shield)
    }

    @Test fun wrongThenTimeoutRevealsWithoutGuessing() = with(engine) {
        down(1, 2)
        up(1)
        tick(1000)
        proceed()
        tick(26_000)
        assertEquals(Phase.REVEAL, phase)
        assertNull(run.wrong)
        assertEquals(1, shield)
        proceed()
        assertEquals(1, run.index)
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
    }

    @Test fun stableProjection() {
        for (age in listOf(0L, 1000L, 2000L, 999999L)) {
            val pods = (0..2).map { project(it, age, false) }
            assertTrue(pods.zipWithNext().all { (a, b) -> b.x - a.x > 80 })
            assertEquals(project(0, 0, true), project(0, age, true))
        }
    }
}
