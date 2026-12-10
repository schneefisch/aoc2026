package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test

class Day08Test {
    @Test
    fun `part 1 example`() {
        assertAnswer(expected = "dceacbed", actual = Day08.part1(readInput(8, example = true)))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = "rdmrwmhvrwbqhvrd", actual = Day08.part1(readInput(8)))
    }

    @Test
    fun `part 2 example`() {
        assertAnswer(expected = "edebcaac", actual = Day08.part2(readInput(8, example = true)))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = "dmbqrvrdmbqhvwrd", actual = Day08.part2(readInput(8)))
    }
}
