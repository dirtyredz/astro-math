package com.dirtyredz.astromath.math

import kotlin.random.Random
import org.junit.Assert.*
import org.junit.Test

class ProblemGeneratorTest {
    @Test fun exactDistinctGradeSets() {
        val generator = ProblemGenerator(Random(42))
        for (grade in 0..5) repeat(100) {
            val questions = generator.patrol(grade)
            assertEquals(6, questions.map { it.prompt }.distinct().size)
            val expected = when (grade) {
                0 -> setOf(Op.ADD)
                1, 2 -> setOf(Op.ADD, Op.SUB)
                3 -> setOf(Op.MUL)
                4 -> setOf(Op.MUL, Op.DIV)
                else -> Op.entries.toSet()
            }
            assertEquals(expected, questions.map { it.op }.toSet())
            for (p in questions) {
                assertEquals(3, p.choices.distinct().size)
                assertEquals(1, p.choices.count { it == p.answer })
                assertTrue(p.choices.all { it >= 0 })
                if (grade <= 2) assertTrue(maxOf(p.a, p.b, p.answer) <= listOf(5, 10, 20)[grade])
                if (grade == 3) assertTrue(p.b in listOf(2, 5, 10))
                if (p.op == Op.DIV) assertTrue(p.b in 1..10 && p.a % p.b == 0 && p.answer in 1..10)
                if (p.op == Op.MUL) assertTrue(p.a in 1..10 && p.b in 1..10)
                if (grade == 5 && p.op in listOf(Op.ADD, Op.SUB))
                    assertTrue(p.a in 10..99 && p.b in 10..99)
            }
        }
    }
}
