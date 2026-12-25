package com.dirtyredz.astromath.math

import kotlin.random.Random

enum class Op(val symbol: String) { ADD("+"), SUB("−"), MUL("×"), DIV("÷") }

data class Problem(val a: Int, val op: Op, val b: Int, val choices: List<Int>) {
    val answer get() = when (op) {
        Op.ADD -> a + b
        Op.SUB -> a - b
        Op.MUL -> a * b
        Op.DIV -> a / b
    }
    val prompt get() = "$a ${op.symbol} $b"
}

class ProblemGenerator(private val random: Random = Random.Default) {
    fun patrol(grade: Int): List<Problem> {
        val ops = when (grade) {
            0 -> listOf(Op.ADD)
            1, 2 -> listOf(Op.ADD, Op.SUB)
            3 -> listOf(Op.MUL)
            4 -> listOf(Op.MUL, Op.DIV)
            5 -> Op.entries
            else -> error("Unknown grade")
        }
        val used = mutableSetOf<String>()
        return List(6) { i ->
            val op = ops[i % ops.size]
            val limit = when (grade) {
                0 -> 5
                1 -> 10
                2 -> 20
                else -> 198
            }
            var p: Problem
            do {
                val x = random.nextInt(1, 11)
                val y = if (grade == 3) listOf(2, 5, 10)[i % 3] else random.nextInt(1, 11)
                val a = if (grade == 5) random.nextInt(10, 100) else random.nextInt(1, limit)
                val b = if (grade == 5) random.nextInt(10, 100) else random.nextInt(1, limit - a + 1)
                p = when (op) {
                    Op.ADD -> Problem(a, op, b, emptyList())
                    Op.SUB -> if (grade == 5) Problem(maxOf(a, b), op, minOf(a, b), emptyList())
                        else Problem(a + b, op, b, emptyList())
                    Op.MUL -> Problem(x, op, y, emptyList())
                    Op.DIV -> Problem(x * y, op, y, emptyList())
                }
            } while (!used.add(p.prompt))
            val offsets = listOf(1, -1, 2, -2, p.b, -p.b)
            val wrong = offsets.map { p.answer + it }.distinct()
                .filter { it in 0..limit }.shuffled(random).take(2)
            p.copy(choices = (wrong + p.answer).shuffled(random))
        }.shuffled(random)
    }
}
