package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test

class Day01Test {
    @Test
    fun `part 1 example`() {
        assertAnswer(expected = 186276, actual = Day01.part1(readInput(1, example = true)))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = 26547168, actual = Day01.part1(readInput(1)))
    }

    @Test
    fun `part 2 example`() {
        assertAnswer(expected = 193050, actual = Day01.part2(readInput(1, example = true)))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = 44242704, actual = Day01.part2(readInput(1)))
    }
}
