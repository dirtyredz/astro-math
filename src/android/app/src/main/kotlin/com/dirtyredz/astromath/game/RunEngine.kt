package com.dirtyredz.astromath.game

import com.dirtyredz.astromath.math.Problem

enum class Attempt { FIRST, RETRY, REVEAL, CORRECTED }

class RunEngine(private val questions: List<Problem>) {
    init { require(questions.size == 6) }

    var index = 0
        private set
    val current get() = questions[index]
    var wrong: Int? = null
        private set
    var hits = 0
        private set
    var bonus = 0
        private set
    val score get() = hits * 10 + bonus
    private var resolved: Attempt? = null

    fun answer(value: Int): Attempt {
        check(resolved == null)
        val result = when {
            value == current.answer && wrong == null -> Attempt.FIRST
            value == current.answer -> Attempt.CORRECTED
            wrong == null -> Attempt.RETRY
            else -> Attempt.REVEAL
        }
        if (result == Attempt.FIRST) hits++
        if (value != current.answer) wrong = value
        if (result != Attempt.RETRY) resolved = result
        return result
    }

    fun advance(earnedBonus: Boolean = false): Boolean {
        check(resolved != null)
        if (earnedBonus && resolved == Attempt.FIRST) bonus += 2
        resolved = null
        wrong = null
        return ++index == questions.size
    }
}
