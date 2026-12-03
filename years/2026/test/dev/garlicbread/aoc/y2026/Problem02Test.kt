package dev.garlicbread.aoc.y2026

import com.google.common.truth.Truth.assertThat
import dev.garlicbread.aoc.core.fileInputProvider
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("2026 Day 2")
internal class Problem02Test {

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        @Test
        @DisplayName("Example Input 1")
        fun `Matches example 1`() {
            val problem = Problem02(fileInputProvider<Problem02>("_1"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(16)
        }

        @Test
        @DisplayName("Example Input 2")
        fun `Matches example 2`() {
            val problem = Problem02(fileInputProvider<Problem02>("_2"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(11)
        }

        @Test
        @DisplayName("Example Input 3")
        fun `Matches example 3`() {
            val problem = Problem02(fileInputProvider<Problem02>("_3"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(30)
        }

        @Test
        @DisplayName("Example Input 4")
        fun `Matches example 4`() {
            val problem = Problem02(fileInputProvider<Problem02>("_4"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(35)
        }

        @Test
        @DisplayName("Actual Input")
        fun `Matches actual`() {
            val problem = Problem02(fileInputProvider<Problem02>())
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(3856)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        @Test
        @DisplayName("Example Input 5")
        fun `Matches example 5`() {
            val problem = Problem02(fileInputProvider<Problem02>("_5"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(32)
        }

        @Test
        @DisplayName("Example Input 6")
        fun `Matches example 6`() {
            val problem = Problem02(fileInputProvider<Problem02>("_6"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(33)
        }

        @Test
        @DisplayName("Example Input 7")
        fun `Matches example 7`() {
            val problem = Problem02(fileInputProvider<Problem02>("_7"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(55)
        }

        @Test
        @DisplayName("Example Input 8")
        fun `Matches example 8`() {
            val problem = Problem02(fileInputProvider<Problem02>("_8"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(103)
        }

        @Test
        @DisplayName("Actual Input")
        fun `Matches actual`() {
            val problem = Problem02(fileInputProvider<Problem02>())
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(6415)
        }
    }
}
