package dev.garlicbread.aoc.y2026

import dev.garlicbread.aoc.core.AocProblem
import dev.garlicbread.aoc.core.InputProvider
import dev.garlicbread.aoc.core.Problem
import dev.garlicbread.aoc.core.fileInputProvider
import dev.garlicbread.aoc.core.solve

fun main() = solve(
    benchmark = false,
) { Problem04() }

@AocProblem(year = 2026, day = 4, name = "Perilous Pier")
class Problem04(
    inputProvider: InputProvider = fileInputProvider<Problem04>()
) : Problem<Any, Any>() {
    override val input = inputProvider.provideStringListInput()

    override fun solvePartOne(): Any {
        return input.sumOf { shortestSequence(it) }
    }

    override fun solvePartTwo(): Any {
        return shortestSequence(input.joinToString(""))
    }

    fun shortestSequence(s: String): Int = (1..s.length).first { i ->
        s.withIndex()
            .groupBy(keySelector = { it.index % i }, valueTransform = { it.value })
            .values
            .all { it.filterNot { c -> c == '?' }.toSet().size <= 1 }
    }
}
