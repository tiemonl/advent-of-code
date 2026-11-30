package dev.garlicbread.aoc.y2025

import dev.garlicbread.aoc.core.AocProblem
import dev.garlicbread.aoc.core.InputProvider
import dev.garlicbread.aoc.core.Problem
import dev.garlicbread.aoc.core.fileInputProvider
import dev.garlicbread.aoc.core.solve

fun main() = solve(
    benchmark = false,
) { Problem02() }

@AocProblem(year = 2025, day = 2, name = "Gift Shop")
class Problem02(
    inputProvider: InputProvider = fileInputProvider<Problem02>()
) : Problem<Long, Long>() {
    override val input = inputProvider.provideStringInput().split(",").map { range ->
        val (start, end) = range.split("-")
        start.toLong() to end.toLong()
    }

    override fun solvePartOne(): Long {
        val invalidIds = buildList {
            input.forEach { (start, end) ->
                for (id in start..end) {
                    val numStr = id.toString()
                    if (numStr.length % 2 == 0)
                        if (numStr.chunked(numStr.length/2).toSet().size == 1)
                            add(id)
                }
            }
        }
        return invalidIds.sumOf { it }
    }

    override fun solvePartTwo(): Long {
        val invalidIds = buildList {
            input.forEach { (start, end) ->
                for (id in start..end) {
                    val numStr = id.toString()
                    for (chunk in numStr.length/2 downTo 1) {
                        if (numStr.length % chunk == 0 && numStr.chunked(chunk).toSet().size == 1) {
                            add(id)
                            break
                        }
                    }
                }
            }
        }
        return invalidIds.sumOf { it }
    }
}
