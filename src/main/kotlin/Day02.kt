package aoc

object Day02 : Day {
    private const val WAYPOINTS = "roygbv"

    override fun part1(input: String): Int = runProgram(input)

    override fun part2(input: String): Int {
        // this includes ONLY THE COUNT, but in the correct order!
        val countPerWaypoint = input
            .groupingBy { pointToNumber(it) }
            .eachCount()

        // furthest move is the same color again, then the one just before it, and so on
        val program = listOf(0, 5, 4, 3, 2, 1)
            .joinToString("") {
                numberToPoint(it)
                    .toString()
                    .repeat(countPerWaypoint[it] ?: 0)
            }

        return runProgram(program)
    }

    /**
     * Way is a repeat of
     * roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...
     * Always starting at the first red (r)
     *
     * Colors as numbers: their index in [WAYPOINTS]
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
        // % does take the "Vorzeichen" of the dividend; mod takes that of the divisor.
        .sumOf { (from, to) -> (to - from - 1).mod(WAYPOINTS.length) + 1 }

    fun pointToNumber(point: Char): Int =
        WAYPOINTS.indexOf(point).also { require(it >= 0) { "Invalid waypoint $point" } }

    fun numberToPoint(number: Int): Char = WAYPOINTS[number]
}
