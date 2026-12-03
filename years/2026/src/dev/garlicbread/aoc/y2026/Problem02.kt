package dev.garlicbread.aoc.y2026

import dev.garlicbread.aoc.core.AocProblem
import dev.garlicbread.aoc.core.InputProvider
import dev.garlicbread.aoc.core.Problem
import dev.garlicbread.aoc.core.fileInputProvider
import dev.garlicbread.aoc.core.solve

fun main() = solve(
    benchmark = false,
) { Problem02() }

@AocProblem(year = 2026, day = 2, name = "Fulminating Farmland")
class Problem02(
    inputProvider: InputProvider = fileInputProvider<Problem02>()
 ): Problem<Any, Any>() {
    override val input = inputProvider.provideStringInput().toCharArray()

    private val direction = listOf('r', 'o', 'y', 'g', 'b', 'v')

    override fun solvePartOne(): Any {
        var currDir = 'r'
        return input.sumOf {
            val sum = distanceTo(currDir, it)
            currDir = it
            sum
        }
    }

    override fun solvePartTwo(): Any {
        val mutableInput = input.toMutableList()
        var currDir = 'r'
        var sum = 0
        while (mutableInput.isNotEmpty()) {
            val currentIndex = direction.indexOf(currDir)
            val distance = (direction.size downTo 1).first { d ->
                direction[(currentIndex + d) % direction.size] in mutableInput
            }
            val nextDir = direction[(currentIndex + distance) % direction.size]
            sum += distance
            currDir = nextDir
            mutableInput.remove(nextDir)
        }
        return sum
    }

    private fun distanceTo(from: Char, to: Char): Int {
        val start = direction.indexOf(from)
        val end = direction.indexOf(to)
        return if (end == start) direction.size else (end - start + direction.size) % direction.size
    }
}
