package aoc

object Day06 : Day {
    override fun part1(input: String): Int {
        val lights = parseLights(input)
        println(lights)
        return eliminateLightsFromCorners(lights)
    }

    private fun eliminateLightsFromCorners(lights: MutableMap<Int, MutableSet<Int>>): Int {
        // find corners
        val corners = lights
            .filterValues { it.size == 2 }
            .keys

        return eliminateUntilOneRemains(corners, lights)
    }

    private fun eliminateUntilOneRemains(
        nextElimination: Set<Int>,
        lights: MutableMap<Int, MutableSet<Int>>
    ): Int {
        require(lights.isNotEmpty()) { "There must be at least one light" }
        require(nextElimination.isNotEmpty()) { "There must be at least one next to eliminate" }
        // termination
        if (lights.size == 1) return lights.keys.single()

        // get new "nextElemination pointsπ
        val newNext = nextElimination
            .flatMap { lights.getValue(it) }
            .filter { it in lights }
            .toSet()

        // remove current
        nextElimination.forEach { lights.remove(it) }

        return eliminateUntilOneRemains(newNext, lights)
    }

    private fun parseLights(input: String): MutableMap<Int, MutableSet<Int>> {
        val lights: MutableMap<Int, MutableSet<Int>> = mutableMapOf()
        input.lines()
            .forEach { line ->
                val (firstStr, connectedStr) = line.split("-")
                val first = firstStr.toInt()
                val connected = connectedStr.split(",")
                    .map { it.toInt() }

                // insert the direct light (first entry)
                connected.forEach { light ->
                    lights.getOrPut(first) { mutableSetOf() }.add(light)
                    lights.getOrPut(light) { mutableSetOf() }.add(first)
                }
            }
        return lights
    }

    override fun part2(input: String): Any = TODO()
}
