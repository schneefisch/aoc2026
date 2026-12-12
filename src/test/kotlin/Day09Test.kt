package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test
import org.junit.jupiter.api.Named.named
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.FieldSource

class Day09Test {

    companion object {
        @JvmField
        val samples = listOf(
            arguments(
                named(
                    "Sample 1", """
                    ...#..
                    ......
                    F...F.
                    L..7..
                    ......
                    ...#..
                """.trimIndent()
                ), 290521
            ),
            arguments(
                named(
                    "small sample", """
                        F-7
                        |#|
                        L-J
                    """.trimIndent()
                ), 50104
            ),
            arguments(
                named(
                    "larger sample", """
                        ..........
                        .|.F..|...
                        ..|....-..
                        ...L.F-..J
                        L...#...-.
                        .....-...|
                        ..7#L..|..
                        |.........
                        ..||..-.-.
                        ..........
                    """.trimIndent()
                ), 1853455
            )
        )

        @JvmField
        val samples2 = listOf(
            arguments(
                named(
                    "Sample 1", """
                    ...#..
                    ......
                    F...F.
                    L..7..
                    ......
                    ...#..
                """.trimIndent()
                ), 662985
            ),
            arguments(
                named(
                    "larger sample", """
                        ..........
                        .|.F..|...
                        ..|....-..
                        ...L.F-..J
                        L...#...-.
                        .....-...|
                        ..7#L..|..
                        |.........
                        ..||..-.-.
                        ..........
                    """.trimIndent()
                ), 2663193
            )
        )
    }

    @ParameterizedTest
    @FieldSource("samples")
    fun `part 1 example`(text: String, expected: Int) {
        assertAnswer(expected = expected, actual = Day09.part1(text))
    }

    @Test
    fun `part 1`() {
        assertAnswer(expected = 7925609561, actual = Day09.part1(readInput(9)))
    }

    @ParameterizedTest
    @FieldSource("samples2")
    fun `part 2 example`(text: String, expected: Int) {
        assertAnswer(expected = expected, actual = Day09.part2(text))
    }

    @Test
    fun `part 2`() {
        assertAnswer(expected = null, actual = Day09.part2(readInput(9)))
    }
}
