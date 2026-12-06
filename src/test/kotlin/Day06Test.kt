package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test

class Day06Test {
    @Test
    fun `part 1 example`() {
        assertAnswer(expected = 6, actual = Day06.part1(readInput(6, example = true)))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = 1024, actual = Day06.part1(readInput(6)))
    }

    @Test
    fun `part 2 example`() {
        assertAnswer(expected = "12,22", actual = Day06.part2(readInput(6, example = true)))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = null, actual = Day06.part2(readInput(6)))
    }
}
