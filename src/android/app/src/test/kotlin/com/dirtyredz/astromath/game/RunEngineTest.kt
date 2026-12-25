package com.dirtyredz.astromath.game

import com.dirtyredz.astromath.math.Op
import com.dirtyredz.astromath.math.Problem
import org.junit.Assert.*
import org.junit.Test

class RunEngineTest {
    private val patrol = RunEngine(List(6) { Problem(3, Op.ADD, 4, listOf(8, 7, 5)) })

    @Test fun unansweredAndWrongAttemptsShareOneRetry() = with(patrol) {
        for (first in listOf(null, 8)) for (second in listOf(null, 5)) {
            assertEquals(Attempt.RETRY, answer(first))
            assertTrue(canRetry)
            assertEquals(first, wrong)
            assertEquals(Attempt.REVEAL, answer(second))
            assertFalse(canRetry)
            assertEquals(second, wrong)
            advance()
            assertNull(wrong)
        }
        assertEquals(0, score)
        assertEquals(Attempt.FIRST, answer(7))
    }

    @Test fun onlyFreshAnswersEarnPoints() = with(patrol) {
        answer(null)
        assertEquals(Attempt.CORRECTED, answer(7))
        assertEquals(0, score)
        advance()
        answer(null)
        restart()
        assertFalse(canRetry)
        assertEquals(Attempt.FIRST, answer(7))
        assertEquals(10, score)
    }
}
