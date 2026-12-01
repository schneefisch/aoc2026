package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test

class Day02Test {
    @Test
    fun `part 1 example`() {
        assertAnswer(expected = null, actual = Day02.part1(readInput(2, example = true)))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = null, actual = Day02.part1(readInput(2)))
    }

    @Test
    fun `part 2 example`() {
        assertAnswer(expected = null, actual = Day02.part2(readInput(2, example = true)))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = null, actual = Day02.part2(readInput(2)))
    }
}
