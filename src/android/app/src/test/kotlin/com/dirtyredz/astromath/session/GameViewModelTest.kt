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
    private var playing = false
    private fun session() = GameViewModel(store, { time }, Dispatchers.Unconfined,
        CoroutineScope(Dispatchers.Unconfined), music = { playing = it })

    @Test fun musicFollowsVisibilityScreenAndSavedChoice() {
        val vm = session()
        assertFalse(playing)
        vm.visibility(true)
        assertTrue(playing)
        vm.locker()
        assertFalse(playing)
        vm.configure(vm.cadet.copy(music = false))
        vm.hub()
        assertFalse(playing)
        val reopened = session()
        reopened.visibility(true)
        assertFalse(reopened.cadet.music)
        assertFalse(playing)
        reopened.start()
        assertFalse(playing)
        reopened.pause()
        reopened.configure(reopened.cadet.copy(music = true))
        assertFalse(playing)
        reopened.resume()
        assertTrue(playing)
        reopened.visibility(false)
        assertFalse(playing)
        reopened.visibility(true)
        assertTrue(playing)
        reopened.pause()
        assertFalse(playing)
        reopened.visibility(false)
        reopened.visibility(true)
        assertFalse(playing)
        reopened.hub()
        assertTrue(playing)
        playPatrol(reopened)
        assertFalse(playing)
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
        assertEquals(72, vm.best)
        assertEquals(72, store.scores[1])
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

    private fun playPatrol(vm: GameViewModel) {
        vm.start()
        repeat(6) {
            val q = vm.flight.run.current
            val lane = q.choices.indexOf(q.answer)
            vm.update {
                down(1, lane)
                up(1)
            }
            time += 650
            vm.update {
                down(2, (lane + 1) % 3)
                up(2)
            }
            time += 1820
            vm.update()
        }
    }
}
