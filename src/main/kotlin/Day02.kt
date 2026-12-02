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
    private fun runProgram(input: String): Int {
        var position = 0
        var distance = 0

        input.toCharArray()
            .map { pointToNumber(it) }
            .forEach { nextWaypoint: Int ->
                // when same colour again, leave position and just count one round to the distance
                if (nextWaypoint == position) {
                    distance += 6
                } else if (nextWaypoint < position) {
                    // I need to round trip once
                    val remainingDistance = 6 - position // I'm at position 0
                    distance += remainingDistance + nextWaypoint
                } else {
                    distance += nextWaypoint - position
                }
                position = nextWaypoint
            }

        return distance
    }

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
