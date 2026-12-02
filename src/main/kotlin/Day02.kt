package aoc

object Day02 : Day {
    override fun part1(input: String): Int = runProgram(input)

    override fun part2(input: String): Int {
        // first, I need to re-arrange
        val sortedCountedWaypoints = input.toCharArray()
            // convert to their numbers, so we can easily sort
            .map { pointToNumber(it) }
            .groupBy { it }
//            .onEach { println("${numberToPoint(it.key)}:${it.value.size}") }
            .mapValues { it.value.size }
            // sorting by their order
            .toSortedMap()

        // add x times r,
        // then y times y
        val program = listOf(0, 5, 4, 3, 2, 1) // intended order
            .map { intendedOrderIndex ->
                val waypoint = numberToPoint(intendedOrderIndex)
                val multiplier = sortedCountedWaypoints[intendedOrderIndex] ?: return@map ""
                return@map waypoint.toString().repeat(multiplier)
            }
            .joinToString("")

        return runProgram(program)
    }

    /**
     * Way is a repeat of
     * roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...
     * Always starting at the first red (r)
     *
     * Colours as numbers
     * r = 0
     * o = 1
     * y = 2
     * g = 3
     * b = 4
     * v = 5
     * Starting at 0
     */
    private fun runProgram(input: String): Int = ("r$input")
        .map { pointToNumber(it) }
        // building pairs of current with next
        .zipWithNext()
        // calculate distance for each pair
        //    ┌─────────────┬─────────────────┬──────────┐
        //    │  from → to  │    Rechnung     │ Ergebnis │
        //    ├─────────────┼─────────────────┼──────────┤
        //    │ r(0) → o(1) │ 0.mod(6) + 1    │ 1        │
        //    ├─────────────┼─────────────────┼──────────┤
        //    │ b(4) → b(4) │ (-1).mod(6) + 1 │ 6        │
        //    ├─────────────┼─────────────────┼──────────┤
        //    │ v(5) → b(4) │ (-2).mod(6) + 1 │ 5        │
        //    └─────────────┴─────────────────┴──────────┘
        // important: diff between `mod` and `%`
        // % does not invert the negative values!
        .sumOf { (from, to) -> (to - from - 1).mod(6) + 1 }

    fun pointToNumber(point: Char): Int = when (point) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> throw IllegalArgumentException("Invalid coordinate $point")
    }

    fun numberToPoint(number: Int): Char = when (number) {
        0 -> 'r'
        1 -> 'o'
        2 -> 'y'
        3 -> 'g'
        4 -> 'b'
        5 -> 'v'
        else -> throw IllegalArgumentException("Invalid number $number")
    }
}
