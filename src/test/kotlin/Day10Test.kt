package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test

class Day10Test {
    @Test
    fun `part 1 example`() {
        assertAnswer(expected = 48384, actual = Day10.part1(readInput(10, example = true)))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = 40609382400L, actual = Day10.part1(readInput(10)))
    }

    @Test
    fun `part 2 example`() {
        assertAnswer(expected = null, actual = Day10.part2(readInput(10, example = true)))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = null, actual = Day10.part2(readInput(10)))
    }
}
