package dev.garlicbread.aoc.y2026

import com.google.common.truth.Truth.assertThat
import dev.garlicbread.aoc.core.fileInputProvider
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("2026 Day 3")
internal class Problem03Test {

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        @Test
        @DisplayName("Example Input 1")
        fun `Matches example 1`() {
            val problem = Problem03(fileInputProvider<Problem03>("_1"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(1)
        }

        @Test
        @DisplayName("Example Input 2")
        fun `Matches example 2`() {
            val problem = Problem03(fileInputProvider<Problem03>("_2"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(1)
        }

        @Test
        @DisplayName("Example Input 3")
        fun `Matches example 3`() {
            val problem = Problem03(fileInputProvider<Problem03>("_3"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(1)
        }

        @Test
        @DisplayName("Example Input 4")
        fun `Matches example 4`() {
            val problem = Problem03(fileInputProvider<Problem03>("_4"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(1)
        }

        @Test
        @DisplayName("Example Input 5")
        fun `Matches example 5`() {
            val problem = Problem03(fileInputProvider<Problem03>("_5"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(2)
        }

        @Test
        @DisplayName("Example Input 6")
        fun `Matches example 6`() {
            val problem = Problem03(fileInputProvider<Problem03>("_6"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(2)
        }

        @Test
        @DisplayName("Example Input 7")
        fun `Matches example 7`() {
            val problem = Problem03(fileInputProvider<Problem03>("_7"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(2)
        }

        @Test
        @DisplayName("Example Input 8")
        fun `Matches example 8`() {
            val problem = Problem03(fileInputProvider<Problem03>("_8"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(2)
        }

        @Test
        @DisplayName("Example Input 9")
        fun `Matches example 9`() {
            val problem = Problem03(fileInputProvider<Problem03>("_9"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(5)
        }

        @Test
        @DisplayName("Example Input 10")
        fun `Matches example 10`() {
            val problem = Problem03(fileInputProvider<Problem03>("_10"))
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(30)
        }

        @Test
        @DisplayName("Actual Input")
        fun `Matches actual`() {
            val problem = Problem03(fileInputProvider<Problem03>())
            val answer = problem.solvePartOne()
            assertThat(answer).isEqualTo(300)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        @Test
        @DisplayName("Example Input 1")
        fun `Matches example 1`() {
            val problem = Problem03(fileInputProvider<Problem03>("_1"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(1)
        }

        @Test
        @DisplayName("Example Input 4")
        fun `Matches example 4`() {
            val problem = Problem03(fileInputProvider<Problem03>("_4"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(5)
        }

        @Test
        @DisplayName("Example Input 11")
        fun `Matches example 11`() {
            val problem = Problem03(fileInputProvider<Problem03>("_11"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(1)
        }

        @Test
        @DisplayName("Example Input 12")
        fun `Matches example 12`() {
            val problem = Problem03(fileInputProvider<Problem03>("_12"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(1)
        }

        @Test
        @DisplayName("Example Input 13")
        fun `Matches example 13`() {
            val problem = Problem03(fileInputProvider<Problem03>("_13"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(1)
        }

        @Test
        @DisplayName("Example Input 14")
        fun `Matches example 14`() {
            val problem = Problem03(fileInputProvider<Problem03>("_14"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(6)
        }

        @Test
        @DisplayName("Example Input 15")
        fun `Matches example 15`() {
            val problem = Problem03(fileInputProvider<Problem03>("_15"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(6)
        }

        @Test
        @DisplayName("Example Input 16")
        fun `Matches example 16`() {
            val problem = Problem03(fileInputProvider<Problem03>("_16"))
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(196)
        }

        @Test
        @DisplayName("Actual Input")
        fun `Matches actual`() {
            val problem = Problem03(fileInputProvider<Problem03>())
            val answer = problem.solvePartTwo()
            assertThat(answer).isEqualTo(1219)
        }
    }
}
