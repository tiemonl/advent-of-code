package dev.garlicbread.aoc.y2026

import dev.garlicbread.aoc.core.AocProblem
import dev.garlicbread.aoc.core.InputProvider
import dev.garlicbread.aoc.core.Problem
import dev.garlicbread.aoc.core.fileInputProvider
import dev.garlicbread.aoc.core.solve
import dev.garlicbread.aoc.models.Point
import dev.garlicbread.aoc.utils.isSafe

fun main() = solve(
    benchmark = false,
) { Problem03() }

@AocProblem(year = 2026, day = 3, name = "Foggy Forest")
class Problem03(
    inputProvider: InputProvider = fileInputProvider<Problem03>()
 ): Problem<Any, Any>() {
    override val input = inputProvider.provideNestedStringListInput()

    override fun solvePartOne(): Any {
        var sum = 0
        for (x in input.indices) {
            for (y in input.indices) {
                if (input[x][y] == "#") {
                    sum += checkSquare(Point(x,y))
                }
            }
        }
        return sum
    }

    override fun solvePartTwo(): Any {
        var sum = 0
        for (x in input.indices) {
            for (y in input.indices) {
                if (input[x][y] == "#") {
                    sum += checkSquare(Point(x,y))
                    sum += checkSquareRotated(Point(x,y))
                }
            }
        }
        return sum
    }

    fun checkSquare(point: Point): Int {
        return (1..input.indices.last).sumOf {
            if (input.isSafe(Point(point.x + it, point.y + it)) && listOf(
                    input[point.x][point.y + it],
                    input[point.x + it][point.y],
                    input[point.x + it][point.y + it]
            ).all {value -> value == input[point.x][point.y]})
                1
            else
                0
        }
    }

    fun checkSquareRotated(point: Point): Int {
        var sum = 0
        for (x in 1..input.indices.last) {
            for (y in 1..input.indices.last) {
                if (input.isSafe(Point(point.x + y, point.y + x)) &&
                    input.isSafe(Point(point.x + x + y, point.y + x - y)) &&
                    input.isSafe(Point(point.x + x, point.y - y)) &&
                            listOf(
                                input[point.x + y][point.y + x],
                                input[point.x + x + y][point.y + x - y],
                                input[point.x + x][point.y - y]
                            ).all { it == input[point.x][point.y] }
                ) {
                    sum += 1
                }
            }
        }
        return sum
    }
}
