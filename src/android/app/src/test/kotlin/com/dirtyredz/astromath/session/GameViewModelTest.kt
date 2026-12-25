package com.dirtyredz.astromath.session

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
        override fun records() = scores.toMap()
        override fun complete(grade: Int, score: Int): Int {
            val best = maxOf(score, scores[grade] ?: 0)
            scores[grade] = best
            return best
        }
        override fun close() = Unit
    }

    @Test fun mutedPatrolReplayAndReopen() {
        val store = Guest()
        var time = 0L
        fun session(): GameViewModel = GameViewModel(store, { time }, Dispatchers.Unconfined,
            CoroutineScope(Dispatchers.Unconfined))
        val vm = session()
        vm.visibility(true)
        vm.locker()
        val pilot = Cadet(5, 2, 3, 1, 3, emoji = true, muted = true, reduced = true)
        vm.configure(pilot)
        vm.hub()
        assertEquals(Screen.HUB, vm.screen)
        vm.start()
        repeat(6) {
            val q = vm.flight.run.current
            val lane = q.choices.indexOf(q.answer)
            vm.update {
                down(1, (lane + .5f) / 3)
                up(1)
            }
            time += 650
            vm.update { down(2, if (lane == 0) 1f else 0f) }
            time += 1820
            vm.update()
        }
        assertEquals(Screen.RESULTS, vm.screen)
        assertEquals(72, store.scores[5])
        vm.start()
        assertEquals(Screen.FLIGHT, vm.screen)
        assertEquals(0, vm.flight.run.score)
        vm.pause()
        vm.hub()
        val restored = session()
        assertEquals(pilot, restored.cadet)
        assertEquals(72, restored.best)
        restored.configure(pilot.copy(grade = 0))
        assertNull(restored.best)
    }
}
