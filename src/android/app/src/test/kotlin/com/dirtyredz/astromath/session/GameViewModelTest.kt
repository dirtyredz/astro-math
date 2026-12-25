package com.dirtyredz.astromath.session

import com.dirtyredz.astromath.cockpit.Phase
import com.dirtyredz.astromath.players.Cadet
import com.dirtyredz.astromath.storage.GuestStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineScope
import org.junit.Assert.*
import org.junit.Test

class GameViewModelTest {
    private class Guest : GuestStore {
        var profile = Cadet(muted = true)
        val scores = mutableMapOf<Int, Int>()
        override fun cadet() = profile
        override fun save(c: Cadet) { profile = c }
        var unavailable = false
        override fun records() = if (unavailable) null else scores.toMap()
        override fun complete(grade: Int, score: Int): Int? {
            if (unavailable) return null
            val best = maxOf(score, scores[grade] ?: 0)
            scores[grade] = best
            return best
        }
        override fun close() = Unit
    }

    private val store = Guest()
    private var time = 0L
    private fun session() = GameViewModel(store, { time }, Dispatchers.Unconfined,
        CoroutineScope(Dispatchers.Unconfined))

    @Test fun losingLastShieldOnFinalQuestionRestartsWithoutSaving() {
        val vm = session()
        vm.visibility(true)
        vm.start()
        val first = vm.flight.run.current
        fun shoot(correct: Boolean) {
            val question = vm.flight.run.current
            val choice = question.choices.indexOfFirst { (it == question.answer) == correct }
            vm.update { down(1, choice); up(1) }
            time += if (correct) 900L else 1000L
            vm.update()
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
        vm.configure(vm.cadet.copy(grade = 2))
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
        vm.save()
        assertEquals(Screen.RESULTS, vm.screen)
        assertEquals(60, vm.best)
        assertEquals(60, store.scores[1])
    }

    @Test fun mutedPatrolReplayAndReopen() {
        val vm = session()
        vm.visibility(true)
        vm.locker()
        val pilot = Cadet(5, 2, 3, 3, hearts = true, muted = true, reduced = true)
        vm.configure(pilot)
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
        restored.configure(pilot.copy(grade = 0))
        assertNull(restored.best)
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
            time += 650
            vm.update()
        }
    }
}
