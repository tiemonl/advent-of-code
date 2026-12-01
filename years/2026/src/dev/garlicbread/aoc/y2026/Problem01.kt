package dev.garlicbread.aoc.y2026

import dev.garlicbread.aoc.core.AocProblem
import dev.garlicbread.aoc.core.InputProvider
import dev.garlicbread.aoc.core.Problem
import dev.garlicbread.aoc.core.fileInputProvider
import dev.garlicbread.aoc.core.solve

fun main() = solve(
    benchmark = false,
) { Problem01() }

@AocProblem(year = 2026, day = 1, name = "Dusty Shed")
class Problem01(
    inputProvider: InputProvider = fileInputProvider<Problem01>()
 ): Problem<Any, Any>() {
    override val input = inputProvider.provideIntListInput()

    override fun solvePartOne(): Any {
        val grouped = input.groupingBy { it }.eachCount().toList().sortedByDescending { it.second }.take(3)

        return grouped.fold(1) { acc, element -> acc * element.first }
    }

    override fun solvePartTwo(): Any {
        val grouped = input.groupingBy { it }.eachCount().toList().sortedBy { it.second }.take(3)

        return grouped.fold(1) { acc, element -> acc * element.first }

    }
}
