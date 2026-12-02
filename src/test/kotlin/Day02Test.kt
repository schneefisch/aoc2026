package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class Day02Test {

    @ParameterizedTest
    @CsvSource(
        delimiter = ':', value = [
            "obbvb:16",
            "roygbv:11",
            "vbgyor:30",
            "vvvvvv:35"
        ]
    )
    fun `part 1 example`(inputProgram: String, expectedDistance: Int) {
        assertAnswer(expected = expectedDistance, actual = Day02.part1(inputProgram))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = 3840, actual = Day02.part1(readInput(2)))
    }

    @ParameterizedTest
    @CsvSource(
        delimiter = ':', value = [
            "rybryb:32",
            "vrvbvg:33",
            "groovyyoyo:55",
            "roygbvroygbvroygbv:103"
        ]
    )
    fun `part 2 example`(inputProgram: String, expectedDistance: Int) {
        assertAnswer(expected = expectedDistance, actual = Day02.part2(inputProgram))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = null, actual = Day02.part2(readInput(2)))
    }
}
