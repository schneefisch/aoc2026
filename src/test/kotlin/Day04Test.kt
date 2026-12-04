package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class Day04Test {
    @ParameterizedTest
    @CsvSource(
        delimiter = ':', value = [
            "rgbrgbrgbr:3",
            "?rv:2",
            "o??v???y:5",
            "??bg?v??:4",
            "??b?????:1",
            "???:1",
            "vo?oo?:5",
            "vo?oo:5"
        ]
    )
    fun `evaluate minimum instructions per line`(input: String, expected: Int) {
        assertAnswer(expected = expected, actual = Day04.minimumInstructions(input))
    }

    @Test
    fun `part 1 example`() {
        assertAnswer(expected = 16, actual = Day04.part1(readInput(4, example = true)))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = 8052, actual = Day04.part1(readInput(4)))
    }

    @Test
    fun `part 2 example`() {
        val testInput = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent()

        assertAnswer(expected = 16, actual = Day04.part2(testInput))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = null, actual = Day04.part2(readInput(4)))
    }
}
