package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test
import org.junit.jupiter.api.Named
import org.junit.jupiter.api.Named.named
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.FieldSource

class Day03Test {
    @ParameterizedTest
    @FieldSource("samples")
    fun `part 1 example`(text: String, expected: Int) {
        assertAnswer(expected = expected, actual = Day03.part1(text))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = 366, actual = Day03.part1(readInput(3)))
    }

    @ParameterizedTest
    @FieldSource("samplesPart2")
    fun `part 2 example`(text: String, expected: Int) {
        assertAnswer(expected = expected, actual = Day03.part2(text))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = 1696, actual = Day03.part2(readInput(3)))
    }

    companion object {
        @JvmField
        val samples = listOf(
            arguments(
                named(
                    "One Square, sample one", """
                    #...#
                    .....
                    .....
                    .....
                    #...#
                """.trimIndent()
                ), 1
            ),
            arguments(
                named(
                    "One square, sample 2", """
                    .#..#
                    .....
                    .....
                    .#..#
                    .....
                """.trimIndent()
                ), 1
            ),
            arguments(
                named(
                    "One square, sample 3", """
                        .....
                        .....
                        .##..
                        .##..
                        .....
                    """.trimIndent()
                ), 1
            ),
            arguments(
                named(
                    "One square, sample 4", """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                    """.trimIndent()
                ), 1
            ),
            arguments(
                named(
                    "Two squares, sample 1", """
                        #..#
                        .##.
                        .##.
                        #..#
                    """.trimIndent()
                ), 2
            ),
            arguments(
                named(
                    "Two square, sample 2", """
                        #...#
                        .....
                        ..#.#
                        .....
                        #.#.#
                    """.trimIndent()
                ), 2
            ),
            arguments(
                named(
                    "Two square, sample 3", """
                        #...#..
                        .......
                        ..#...#
                        .......
                        #...#..
                        .......
                        ..#...#
                    """.trimIndent()
                ), 2
            ),
            arguments(
                named(
                    "Two square, sample 4", """
                        .##..
                        .##.#
                        .....
                        #.##.
                        ..##.
                    """.trimIndent()
                ), 2
            ),
            arguments(
                named(
                    "Five squares", """
                        #.#.#
                        .....
                        #.#.#
                        .....
                        #.#.#
                    """.trimIndent()
                ), 5
            ),
            arguments(
                named(
                    "Thirty squares", """
                        #####
                        #####
                        #####
                        #####
                        #####
                    """.trimIndent()
                ), 30
            )
        )

        val samplesPart2 = listOf(
            arguments(
                named(
                    "One square, sample 1", """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                    """.trimIndent()
                ), 1
            ),
            arguments(
                named(
                    "One square, sample 2", """
                        .#...
                        ....#
                        .....
                        #....
                        ...#.
                    """.trimIndent()
                ), 1
            ),
            arguments(
                named(
                    "One square, sample 3", """
                        ..#..
                        .....
                        #...#
                        .....
                        ..#..
                    """.trimIndent()
                ), 1
            ),
            arguments(
                named(
                    "One square, sample 4", """
                        ....#..
                        .......
                        #......
                        .......
                        ......#
                        .......
                        ..#....
                    """.trimIndent()
                ), 1
            ),
            arguments(
                named(
                    "Six squares, s1", """
                        #..#..#
                        .......
                        .......
                        #..#..#
                        .......
                        .......
                        #..#..#
                    """.trimIndent()
                ), 6
            ),
            arguments(
                named(
                    "Six square, s2", """
                        ..#....
                        ....#..
                        .#....#
                        ...#...
                        #....#.
                        ..#....
                        ....#..
                    """.trimIndent()
                ), 6
            ),
            arguments(
                named(
                    "Five squares", """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                    """.trimIndent()
                ), 5
            ),
            arguments(
                named(
                    "many squares", """
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                    """.trimIndent()
                ), 196
            )
        )
    }
}
