package com.dirtyredz.astromath.game

import com.dirtyredz.astromath.math.Problem

enum class Attempt { FIRST, RETRY, REVEAL, CORRECTED }

class RunEngine(private val questions: List<Problem>) {
    companion object {
        const val QUESTION_COUNT = 6
        const val HIT_POINTS = 10
        const val DODGE_POINTS = 2
        const val MAX_SCORE = QUESTION_COUNT * (HIT_POINTS + DODGE_POINTS)
    }

    init { require(questions.size == QUESTION_COUNT) }

    var index = 0
        private set
    val current get() = questions[index]
    var wrong: Int? = null
        private set
    var hits = 0
        private set
    var dodges = 0
        private set
    val assisted get() = QUESTION_COUNT - hits
    val hitPoints get() = hits * HIT_POINTS
    val bonus get() = dodges * DODGE_POINTS
    val score get() = hitPoints + bonus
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
        if (earnedBonus && resolved == Attempt.FIRST) dodges++
        resolved = null
        wrong = null
        return ++index == questions.size
    }
}
