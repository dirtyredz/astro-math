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

    @Test fun trailsKeepPaceThroughMissImpactAndRetryExceptWhilePaused() = with(engine) {
        fun checkTravel(ms: Long) {
            tick(elapsed + ms)
            assertEquals(elapsed * 134f / 25_000, trailOffset(), .001f)
        }
        checkTravel(500)
        down(1, 0)
        up(1)
        repeat(10) {
            missDrawn(elapsed)
            checkTravel(100)
        }
        missDrawn(elapsed)
        checkTravel(300)
        assertEquals(Phase.MISS, phase)
        checkTravel(300)
        assertEquals(Phase.RETRY, phase)
        checkTravel(700)
        val before = trailOffset()
        proceed()
        assertEquals(before, trailOffset(), 0f)
        pause()
        tick(5000)
        resume(6000)
        assertEquals(before, trailOffset(), 0f)
        tick(6100)
        assertEquals(before + .536f, trailOffset(), .001f)
    }

    @Test fun jumpPreviewsWithoutAcceptingTapsOrSpendingApproachTime() = with(engine) {
        down(1, 1)
        up(1)
        tick(433)
        assertEquals(Chain.SPLIT, chain())
        tick(434)
        assertEquals(Phase.JUMP, phase)
        assertEquals(434 * 134f / 25_000, trailOffset(), .001f)
        assertEquals(0L, age)
        assertEquals(10, displayScore)
        assertEquals(1, energy)
        assertEquals(0, run.index)
        assertNull(chain())
        tick(1533)
        assertEquals(1, energy)
        down(2, 0)
        tick(1534)
        up(2)
        assertEquals(Phase.AIM, phase)
        assertEquals(1534 * 134f / 25_000, trailOffset(), .001f)
        assertEquals(1, run.index)
        assertEquals(0L, age)
        tick(26_533)
        assertEquals(Phase.AIM, phase)
        tick(26_534)
        assertEquals(Phase.RETRY, phase)
    }

    @Test fun perfectPatrol() = with(engine) {
        repeat(6) {
            down(1, 1)
            up(1)
            assertEquals(Phase.HIT, phase)
            tick(elapsed + 650)
            if (it < 5) {
                assertEquals(Phase.JUMP, phase)
                tick(elapsed + 1100)
            }
            assertEquals(it + 1, run.index)
            assertEquals(if (it == 5) Phase.DONE else Phase.AIM, phase)
        }
        assertEquals(60, RunEngine.MAX_SCORE)
        assertEquals(RunEngine.MAX_SCORE, run.score)
        assertEquals(0, run.assisted)
    }

    @Test fun stallBeforeFirstDrawCannotSkipLaunch() = with(engine) {
        down(1, 0)
        up(1)
        tick(650)
        assertEquals(0L, age)
        tick(2100)
        assertEquals(Phase.MISS, phase)
        assertEquals(3, shield)
        assertEquals(0L, age)
        missDrawn(3100)
        tick(3116)
        assertEquals(16L, age)
        assertEquals(3116L, elapsed)
    }

    @Test fun midShotStallAndRepeatedTicksSpendOnlyOneDrawStep() = with(engine) {
        down(1, 2)
        up(1)
        repeat(4) {
            missDrawn(elapsed)
            tick(elapsed + 100)
        }
        missDrawn(elapsed)
        tick(1500)
        tick(2600)
        assertEquals(500L, age)
        assertEquals(Phase.MISS, phase)
        assertEquals(3, shield)
        val rock = FlightGeometry(412f, 915f).project(fired, approach, false)
        assertTrue(checkNotNull(Miss(age, false).bolt(rock)).y < rock.y - rock.radius)
        repeat(5) {
            missDrawn(elapsed)
            tick(elapsed + 100)
        }
        assertEquals(1000L, age)
        assertEquals(0f, Miss(age, false).travel, 0f)
        missDrawn(elapsed)
        tick(elapsed + 599)
        assertEquals(3, shield)
        tick(elapsed + 1)
        assertEquals(Phase.RETRY, phase)
        assertEquals(2, shield)
    }

    @Test fun disablingMotionDuringApproachCannotBringBackTheBeamOrHitTwice() = with(engine) {
        down(1, 0)
        up(1)
        drawShot()
        tick(1200)
        pause()
        resume(5000)
        assertNull(Miss(age, true).bolt(FlightGeometry(412f, 915f).project(fired, approach, true)))
        tick(5000, reduced = true)
        assertEquals(Phase.RETRY, phase)
        tick(7000)
        assertEquals(2, shield)
    }

    private fun CockpitEngine.drawShot() {
        repeat(10) {
            missDrawn(elapsed)
            tick(elapsed + 100)
        }
        missDrawn(elapsed)
    }

    @Test fun boltPassesClearOfEveryTargetBeforeItClosesOnTheShield() {
        val view = FlightGeometry(240f, 480f)
        for (i in 0..2) for (step in 0..100) {
            val rock = view.project(i, step / 100f, false)
            val launch = checkNotNull(Miss(0, false).bolt(rock))
            val pass = checkNotNull(Miss(450, false).bolt(rock))
            assertTrue(launch.y > rock.y)
            assertTrue(pass.y < rock.y - rock.radius)
            assertTrue(checkNotNull(Miss(225, false).bolt(rock)).y in pass.y..launch.y)
            assertEquals(pass, Miss(999, false).bolt(rock))
            assertEquals(206f, launch.tailX, 0f)
            assertEquals(655f, launch.tailY, 0f)
            assertEquals(launch.tailX, pass.tailX, 0f)
            assertEquals(launch.tailY, pass.tailY, 0f)
            val dx = pass.x - pass.tailX
            val dy = pass.y - pass.tailY
            val clearance = kotlin.math.abs(dx * (rock.y - pass.tailY) - dy * (rock.x - pass.tailX)) /
                kotlin.math.hypot(dx, dy)
            assertTrue(clearance > rock.radius + 5f)
            assertEquals(0f, Miss(1000, false).travel, 0f)
            assertNull(Miss(1000, false).bolt(rock))
            assertEquals(.25f, Miss(1300, false).travel, .001f)
            assertEquals(1f, Miss(1600, false).travel, 0f)
            val still = checkNotNull(Miss(0, true).bolt(rock))
            assertTrue(still.y < rock.y - rock.radius)
            assertEquals(still, Miss(899, true).bolt(rock))
            assertEquals(0f, Miss(899, true).travel, 0f)
        }
    }

    @Test fun eachImpactCostsOneShieldWithoutRecharging() = with(engine) {
        repeat(2) { miss ->
            down(1, 0)
            up(1)
            assertEquals("Missed! 3 + 4 = 7", missMessage)
            tick(elapsed + 1100)
            assertEquals(0L, age)
            drawShot()
            tick(elapsed + 599)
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
        tick(elapsed + 434)
        tick(elapsed + 1100)
        assertEquals(2, run.index)
        assertEquals(1, shield)
    }

    @Test fun thirdImpactEndsPatrolAndRestartsSameLevel() = with(engine) {
        val first = run.current
        down(1, 1)
        up(1)
        tick(434)
        tick(1534)
        repeat(3) {
            down(1, 0)
            up(1)
            drawShot()
            tick(elapsed + if (it == 2) 3000L else 600L)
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
        drawShot()
        tick(1600)
        proceed()
        down(2, 1)
        up(2)
        assertEquals(Phase.CORRECTED, phase)
        tick(2200)
        assertEquals("All clear!", clearMessage)
        assertEquals(Phase.JUMP, phase)
        assertEquals(0, displayScore)
        assertEquals(1, energy)
        tick(3300)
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
        tick(25_433)
        tick(26_532)
        assertEquals(Phase.JUMP, phase)
        pause()
        tick(99_000)
        resume(99_000)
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
        assertEquals(Phase.JUMP, phase)
        assertEquals(0L, age)
        tick(110_000)
        assertEquals(Phase.AIM, phase)
        assertEquals(0L, age)
        assertEquals(2, shield)
    }

    @Test fun wrongThenTimeoutRevealsWithoutGuessing() = with(engine) {
        down(1, 2)
        up(1)
        drawShot()
        tick(1600)
        proceed()
        tick(26_600)
        assertEquals(Phase.REVEAL, phase)
        assertNull(run.wrong)
        assertEquals(1, shield)
        proceed()
        assertEquals(1, run.index)
    }

    @Test fun targetsFollowProjectionAndHaveRoomForFingerPads() {
        for (width in listOf(240f, 320f, 412f, 768f)) {
            val height = width * 1.8f
            val view = FlightGeometry(width, height)
            for (step in 0..100) for (reduced in listOf(false, true)) {
                val t = step / 100f
                for (i in 0..2) {
                    val p = view.project(i, t, reduced)
                    for (dx in listOf(-28f, 28f)) for (dy in listOf(-28f, 28f)) {
                        assertEquals(i, view.targetAt(p.x * width / 412 + dx,
                            p.y * height / 915 + dy, t, reduced))
                    }
                }
                assertNull(view.targetAt(width / 2, height * .9f, t, reduced))
            }
        }
    }

    @Test fun stableProjection() = with(FlightGeometry(412f, 915f)) {
        assertEquals(Asteroid(125f, 328f, .5f), project(0, -1f, false))
        assertEquals(Asteroid(206f, 423.5f, .74f), project(1, .5f, false))
        assertEquals(Asteroid(331f, 342f, .98f), project(2, 2f, false))
        for (t in listOf(0f, .5f, .99996f, 1f)) {
            val rocks = (0..2).map { project(it, t, false) }
            assertTrue(rocks.zipWithNext().all { (a, b) -> b.x - a.x > a.radius + b.radius })
            for (i in 0..2) assertEquals(project(i, 1f, false), project(i, t, true))
        }
    }

    @Test fun singleBeamSplitsToBothOtherFrozenTargets() = with(engine) {
        for (i in 0..2) {
            assertEquals(setOf(0, 1, 2) - i, setOf(fragmentTarget(i, 0), fragmentTarget(i, 1)))
        }
        tick(12_500)
        down(1, 1)
        up(1)
        assertEquals(Chain.BEAM, chain())
        tick(12_800)
        assertEquals(Chain.SPLIT, chain())
        assertEquals(0, displayScore)
        assertEquals(0, energy)
        tick(13_000)
        assertEquals(10, displayScore)
        assertEquals(1, energy)
        assertEquals(Phase.JUMP, phase)
        assertEquals(.5f, approach, 0f)
    }
}
