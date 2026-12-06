package aoc

object Day06 : Day {
    override fun part1(input: String): Int {
        val lights = parseLights(input)
        println(lights)
        return eliminateLightsFromCorners(lights)
    }

    private fun eliminateLightsFromCorners(lights: MutableMap<Int, MutableSet<Int>>): Int {
        // find corners
        val corners = lights.filter { lightEntry -> lightEntry.value.size == 2 }
            .map { it.key }
            .toSet()

        return eliminateUntilOneRemains(corners, lights)
    }

    private fun eliminateUntilOneRemains(
        nextElimination: Set<Int>,
        lights: MutableMap<Int, MutableSet<Int>>
    ): Int {
        require(lights.isNotEmpty()) { "There must be at least one light" }
        require(nextElimination.isNotEmpty()) { "There must be at least one next to eliminate" }
        // termination
        if (lights.size < 2) return lights.keys.single()

        // get new "nextElemination points
        val newNext = nextElimination.flatMap { lights[it].orEmpty() }.toSet()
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
                    addConnection(lights, first, light)
                    addConnection(lights, light, first)
                }
            }
        return lights
    }

    private fun addConnection(
        lights: MutableMap<Int, MutableSet<Int>>,
        first: Int,
        second: Int
    ) {
        if (lights.containsKey(first)) {
            // add connections to existing
            lights[first]?.add(second)
        } else {
            // add new entry
            lights[first] = mutableSetOf(second)
        }
    }

    override fun part2(input: String): Any = TODO()
}
