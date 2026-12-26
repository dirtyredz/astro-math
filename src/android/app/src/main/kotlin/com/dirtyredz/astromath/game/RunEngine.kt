package com.dirtyredz.astromath.game

import com.dirtyredz.astromath.math.Problem

enum class Attempt { FIRST, RETRY, REVEAL, CORRECTED }

class RunEngine(private val questions: List<Problem>) {
    companion object {
        const val QUESTION_COUNT = 6
        const val HIT_POINTS = 10
        const val MAX_SCORE = QUESTION_COUNT * HIT_POINTS
    }

    init { require(questions.size == QUESTION_COUNT) }

    var index = 0
        private set
    val current get() = questions[index]
    val next get() = questions.getOrNull(index + 1)
    var wrong: Int? = null
        private set
    var hits = 0
        private set
    val assisted get() = QUESTION_COUNT - hits
    val score get() = hits * HIT_POINTS
    private var resolved = false
    private var missed = false
    val canRetry get() = missed && !resolved

    fun answer(value: Int?): Attempt {
        check(!resolved)
        val result = when {
            value == current.answer && !missed -> Attempt.FIRST
            value == current.answer -> Attempt.CORRECTED
            !missed -> Attempt.RETRY
            else -> Attempt.REVEAL
        }
        if (result == Attempt.FIRST) hits++
        if (value != current.answer) {
            missed = true
            wrong = value
        }
        resolved = result != Attempt.RETRY
        return result
    }

    fun restart() {
        index = 0
        hits = 0
        missed = false
        wrong = null
        resolved = false
    }

    fun advance(): Boolean {
        check(resolved)
        resolved = false
        missed = false
        wrong = null
        return ++index == questions.size
    }
}
