package dev.garlicbread.aoc.y2025

import com.google.common.truth.Truth.assertThat
import dev.garlicbread.aoc.core.StringInputProvider
import dev.garlicbread.aoc.core.fileInputProvider
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("2025 Day 2")
internal class Problem02Test {

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        @Test
        @DisplayName("Example Input 1")
        fun `Matches example 1`() {
            val problem = Problem02(fileInputProvider<Problem02>("_1"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(1227775554)
        }

        @Test
        @DisplayName("Actual Input")
        fun `Matches actual`() {
            val problem = Problem02(fileInputProvider<Problem02>())
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(26255179562)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        @Test
        @DisplayName("Example Input 1")
        fun `Matches example 1`() {
            val problem = Problem02(fileInputProvider<Problem02>("_1"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(4174379265)
        }

        @Test
        @DisplayName("Actual Input")
        fun `Matches actual`() {
            val problem = Problem02(fileInputProvider<Problem02>())
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(31680313976)
        }
    }
}
