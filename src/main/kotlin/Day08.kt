package aoc

object Day08 : Day {
    override fun part1(input: String): Any {
        val (seed, startText, lengthText) = input.lines()
            .map { it.substringAfter(": ") }
        val start = startText.toInt()
        val length = lengthText.toInt()

        val stringBuilder = StringBuilder(seed)
        var n = 1
        while (stringBuilder.length < (start + length)) {
            // get N characters starting from Position N
            stringBuilder.append(
                stringBuilder
                    .substring(n - 1, n - 1 + n)
                    .reversed()
            )
            n++
        }

        return stringBuilder.substring(start - 1, start + length - 1)
    }

    override fun part2(input: String): Any {


        return ""
    }
}
