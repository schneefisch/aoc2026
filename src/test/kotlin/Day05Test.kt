package aoc

import aoc.Day05.parseButton
import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.math.exp
import kotlin.test.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class Day05Test {
    @Test
    fun `part 1 example`() {
        assertAnswer(expected = 4268, actual = Day05.part1(readInput(5, example = true)))
    }

    @ParameterizedTest
    @CsvSource(
        delimiter = ':', value = [
            "1:[1->5]:5",
            "123:[2->5]:153",
            "0:[9]:9",
            "3:[3]:33",
            "9:[*9]:81",
            "81:[/9]:9",
            "123:[oct]:173",
            "565:[bksp]:56"
        ]
    )
    fun `pressButton examples`(startvalue: Int, button: String, result: Int) {
        assertAnswer(expected = result, parseButton(button).press(startvalue))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = 17893, actual = Day05.part1(readInput(5)))
    }

    @Test
    fun `part 2 example`() {
        assertAnswer(expected = 35332647, actual = Day05.part2(readInput(5, example = true)))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = 45651060, actual = Day05.part2(readInput(5)))
    }
}
