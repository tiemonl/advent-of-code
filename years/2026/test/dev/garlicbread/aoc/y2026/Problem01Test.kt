package dev.garlicbread.aoc.y2026

import com.google.common.truth.Truth.assertThat
import dev.garlicbread.aoc.core.fileInputProvider
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("2026 Day 1")
internal class Problem01Test {

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        @Test
        @DisplayName("Example Input 1")
        fun `Matches example 1`() {
            val problem = Problem01(fileInputProvider<Problem01>("_1"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(186276)
        }

        @Test
        @DisplayName("Actual Input")
        fun `Matches actual`() {
            val problem = Problem01(fileInputProvider<Problem01>())
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(208811148)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        @Test
        @DisplayName("Example Input 1")
        fun `Matches example 1`() {
            val problem = Problem01(fileInputProvider<Problem01>("_1"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(193050)
        }

        @Test
        @DisplayName("Actual Input")
        fun `Matches actual`() {
            val problem = Problem01(fileInputProvider<Problem01>())
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(36672000)
        }
    }
}
