package aoc

import aoc.shared.Point
import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test

class Day07Test {
    @Test
    fun `part 1 example`() {
        assertAnswer(expected = Point(10185, 13797), actual = Day07.part1(readInput(7, example = true)))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = Point(17946, 15472), actual = Day07.part1(readInput(7)))
    }

    @Test
    fun `part 2 example`() {
        assertAnswer(expected = null, actual = Day07.part2(readInput(7, example = true)))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = null, actual = Day07.part2(readInput(7)))
    }
}
