package com.dirtyredz.astromath.session

import com.dirtyredz.astromath.cockpit.Phase
import com.dirtyredz.astromath.players.*
import com.dirtyredz.astromath.storage.PlayerStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineScope
import org.junit.Assert.*
import org.junit.Test

class GameViewModelTest {
    private class Guest : PlayerStore {
        var profile = Player("Guest", Picture.SHIP)
        var device = DeviceSettings(muted = true)
        val scores = mutableMapOf<Int, Int>()
        var unavailable = false
        var loadFailed = false
        val attempts = mutableListOf<RunCommit>()
        override fun settings() = device
        override fun configure(settings: DeviceSettings) { device = settings }
        override fun load(): PlayerSession? {
            if (loadFailed) return null
            val points = scores[profile.cadet.grade]
            val records = if (unavailable || points == null) emptyMap() else mapOf(profile.id to points)
            return PlayerSession(profile, listOf(profile), records)
        }
        override fun select(id: String) = load()
        override fun save(player: Player): PlayerSession? {
            profile = player
            return load()
        }
        override fun complete(run: RunCommit): CommittedRun? {
            attempts.add(run)
            if (unavailable) return null
            val grade = run.launch.grade
            val previous = scores[grade] ?: 0
            val best = maxOf(run.score, previous)
            scores[grade] = best
            return CommittedRun(run, best, best > previous)
        }
        override fun close() = Unit
    }

    private val store = Guest()
    private var time = 0L
    private fun session() = GameViewModel(store, { time }, Dispatchers.Unconfined,
        CoroutineScope(Dispatchers.Unconfined))

    private fun GameViewModel.customize(value: Cadet) {
        navigate(Screen.LOCKER)
        navigate(Screen.CUSTOMIZE)
        savePilot(player.copy(cadet = value))
        hub()
    }

    @Test fun missLocksInputAndCostsOneShieldOnlyAfterResumedFlight() {
        for (motion in listOf(true, false)) {
            val vm = session()
            vm.configure(vm.settings.withMotion(motion))
            vm.visibility(true)
            vm.start()
            val q = vm.flight.run.current
            val wrong = q.choices.indexOfFirst { it != q.answer }
            val correct = q.choices.indexOf(q.answer)
            vm.update { down(1, wrong); up(1) }
            time += 1100
            vm.update()
            assertEquals(0L, vm.flight.age)
            vm.missDrawn()
            time += 100
            vm.update { down(2, correct); up(2); proceed() }
            vm.pause()
            time += 5000
            vm.resume()
            vm.update()
            assertEquals(100L, vm.flight.age)
            repeat(if (motion) 9 else 7) {
                vm.missDrawn()
                time += 100
                vm.update()
            }
            vm.missDrawn()
            time += if (motion) 599L else 99L
            vm.update { down(3, correct); up(3); proceed() }
            vm.visibility(false)
            time += 5000
            vm.update()
            vm.visibility(true)
            vm.update()
            assertEquals(Phase.MISS, vm.phase)
            assertEquals(wrong, vm.flight.fired)
            assertEquals(3, vm.flight.shield)
            time++
            vm.update()
            assertEquals(Phase.RETRY, vm.phase)
            assertEquals(0L, vm.flight.age)
            assertEquals(2, vm.flight.shield)
            time += 500
            vm.update()
            assertEquals(2, vm.flight.shield)
            assertSame(q, vm.flight.run.current)
        }
    }

    @Test fun motionOffHoldsOnlyFor360ResumedMilliseconds() {
        val vm = session()
        vm.configure(vm.settings.withMotion(false))
        vm.visibility(true)
        vm.start()
        val q = vm.flight.run.current
        vm.update { down(1, q.choices.indexOf(q.answer)); up(1) }
        time = 434
        vm.update()
        assertEquals(Phase.JUMP, vm.phase)
        vm.visibility(false)
        time += 5000
        vm.visibility(true)
        time += 359
        vm.update()
        assertEquals(Phase.JUMP, vm.phase)
        assertSame(q, vm.flight.run.current)
        time++
        vm.update()
        assertEquals(Phase.AIM, vm.phase)
        assertEquals(0L, vm.flight.age)
        assertEquals(1, vm.flight.run.index)
    }

    @Test fun losingLastShieldOnFinalQuestionRestartsWithoutSaving() {
        val vm = session()
        vm.visibility(true)
        vm.start()
        val first = vm.flight.run.current
        fun shoot(correct: Boolean) {
            val question = vm.flight.run.current
            val choice = question.choices.indexOfFirst { (it == question.answer) == correct }
            vm.update { down(1, choice); up(1) }
            if (!correct) {
                repeat(10) {
                    vm.missDrawn()
                    time += 100
                    vm.update()
                }
                vm.missDrawn()
            }
            time += vm.phase.duration - vm.flight.age
            vm.update()
            if (correct) {
                time += Phase.JUMP.duration
                vm.update()
            }
        }
        shoot(false)
        vm.update { proceed() }
        shoot(true)
        repeat(4) { shoot(true) }
        assertEquals(5, vm.flight.run.index)
        shoot(false)
        vm.update { proceed() }
        time += 25_000
        vm.update()
        assertEquals(Phase.GAME_OVER, vm.phase)
        assertTrue(store.scores.isEmpty())
        assertEquals(0, vm.flight.shield)
        vm.pause()
        time += 5000
        vm.resume()
        vm.update()
        assertEquals(0, vm.flight.shield)
        time += 1500
        vm.update()
        assertEquals(Screen.FLIGHT, vm.screen)
        assertSame(first, vm.flight.run.current)
        assertEquals(3, vm.flight.shield)
        assertTrue(store.scores.isEmpty())
    }

    @Test fun pausedAndBackgroundTimeCannotConsumeAttempt() {
        val vm = session()
        vm.visibility(true)
        vm.start()
        val q = vm.flight.run.current
        time = 24_999
        vm.update { down(1, q.choices.indexOf(q.answer)) }
        vm.pause()
        time += 50_000
        vm.resume()
        vm.update { up(1) }
        assertEquals(Phase.AIM, vm.phase)
        vm.update { down(2, 0) }
        vm.visibility(false)
        time += 50_000
        vm.update()
        vm.visibility(true)
        vm.update { up(2) }
        assertEquals(Phase.AIM, vm.phase)
        vm.update { down(3, q.choices.indexOf(q.answer)) }
        time++
        vm.update { up(3) }
        assertEquals(Phase.RETRY, vm.phase)
        assertEquals(2, vm.flight.shield)
        assertNull(vm.flight.run.wrong)
    }

    @Test fun olderBestsDisplayInWholeHitsWithinThePatrolCeiling() {
        store.scores[1] = 72
        store.scores[2] = 48
        val vm = session()
        assertEquals(60, vm.best)
        vm.customize(vm.cadet.copy(grade = 2))
        assertEquals(40, vm.best)
        vm.visibility(true)
        playPatrol(vm)
        assertEquals(60, vm.best)
        assertEquals(72, store.scores[1])
    }

    @Test fun unavailableRecordsAllowPlayAndRetry() {
        store.scores[1] = 10
        store.unavailable = true
        val vm = session()
        assertEquals(Screen.HUB, vm.screen)
        assertNull(vm.best)
        vm.visibility(true)
        playPatrol(vm)
        assertEquals(Screen.FAILED, vm.screen)
        assertNull(vm.best)
        assertEquals(10, store.scores[1])

        store.unavailable = false
        vm.hub()
        vm.navigate(Screen.PILOTS)
        vm.start()
        assertEquals(Screen.FAILED, vm.screen)
        vm.retry()
        assertSame(store.attempts.first(), store.attempts.last())
        assertEquals(Screen.RESULTS, vm.screen)
        assertEquals(60, vm.best)
        assertEquals(60, store.scores[1])
    }

    @Test fun mutedPatrolReplayAndReopen() {
        val vm = session()
        vm.visibility(true)
        vm.navigate(Screen.LOCKER)
        val pilot = Cadet(5, 2, 3, 3, eyes = 5)
        vm.configure(vm.settings.withMotion(false))
        vm.customize(pilot)
        vm.hub()
        assertEquals(Screen.HUB, vm.screen)
        playPatrol(vm)
        assertEquals(Screen.RESULTS, vm.screen)
        assertEquals(60, store.scores[5])
        vm.start()
        assertEquals(Screen.FLIGHT, vm.screen)
        assertEquals(0, vm.flight.run.score)
        vm.pause()
        vm.hub()
        val restored = session()
        assertEquals(pilot, restored.cadet)
        assertEquals(60, restored.best)
        assertFalse(restored.settings.motionOn)
        restored.customize(pilot.copy(grade = 0))
        assertNull(restored.best)
    }

    @Test fun delayedLoadAndSaveBlockSwitchingAndBindResultsToLaunch() {
        val queue = ArrayDeque<Runnable>()
        val io = object : kotlinx.coroutines.CoroutineDispatcher() {
            override fun dispatch(context: kotlin.coroutines.CoroutineContext, block: Runnable) {
                queue.addLast(block)
            }
        }
        store.loadFailed = true
        val vm = GameViewModel(store, { time }, io, CoroutineScope(Dispatchers.Unconfined))
        vm.start()
        assertEquals(Screen.LOADING, vm.screen)
        queue.removeFirst().run()
        assertEquals(Screen.LOAD_FAILED, vm.screen)
        store.loadFailed = false
        vm.retry()
        queue.removeFirst().run()
        val first = vm.player
        vm.navigate(Screen.PILOTS)
        vm.navigate(Screen.ADD)
        val other = Player(first.nickname, Picture.MOON, Cadet(grade = 4))
        vm.savePilot(other)
        vm.select(first, true)
        assertEquals(Screen.LOADING, vm.screen)
        queue.removeFirst().run()
        vm.visibility(true)
        vm.start()
        vm.navigate(Screen.PILOTS)
        vm.select(first, true)
        assertEquals(Screen.FLIGHT, vm.screen)
        vm.pause()
        vm.hub()
        assertTrue(store.attempts.isEmpty())
        playPatrol(vm)
        assertEquals(Screen.SAVING, vm.screen)
        vm.back()
        vm.select(first, false)
        vm.retry()
        assertEquals(Screen.SAVING, vm.screen)
        queue.removeFirst().run()
        assertEquals(Screen.RESULTS, vm.screen)
        assertEquals(other, vm.result.receipt.launch.player)
        assertEquals(4, vm.result.receipt.launch.grade)
        assertEquals(1, store.attempts.size)
        playPatrol(vm)
        queue.removeFirst().run()
        assertNotEquals(store.attempts.first().launch.id, vm.result.receipt.launch.id)
    }

    private fun playPatrol(vm: GameViewModel) {
        vm.start()
        repeat(6) {
            val q = vm.flight.run.current
            val choice = q.choices.indexOf(q.answer)
            vm.update {
                down(1, choice)
                up(1)
            }
            time += Phase.HIT.duration
            vm.update()
            if (vm.phase == Phase.JUMP) {
                time += Phase.JUMP.duration
                vm.update()
            }
        }
    }
}
