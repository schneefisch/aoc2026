package aoc

import aoc.shared.Point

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

    override fun part2(input: String): Point = orientedPosition(input)

    internal fun orientedPosition(
        input: String,
        light: Int = 2026,
        targetOfLight1: Point = Point(47, 30),
        targetOfLight2: Point = Point(29, 59),
        targetOfLight3: Point = Point(56, 35),
    ): Point {
        val grid = placeLightsInGrid(parseLights(input))
            // I only need the four points, 1,2,3 and the "light" I'm searching
            .filter { it.key in setOf(1, 2, 3, light) }
            .toSortedMap()
            .values
            .toList()

        // first rotate and flip, since these orientations work around 0,0
        // then translate to the correct position

        // create all possible rotations
        // there are 8 possible rotations and flips
        val rotatedGrids: MutableList<List<Point>> = mutableListOf()
        rotatedGrids.add(grid)
        var tmpGrid = grid
        for (i in 1..3) {
            // rotate
            tmpGrid = tmpGrid.map { it.rotate() }
            rotatedGrids.add(tmpGrid)
        }

        // flip all 4, resulting in 8 orientations
        rotatedGrids += rotatedGrids.map { points -> points.map { it.flip() } }

        var wantedOrientation: List<Point> = emptyList()

        rotatedGrids.forEach { grid ->
            // check if vectors are matching

            val vectorOneTwo = grid[1] - grid[0] // P2 - P1
            val vectorOneThree = grid[2] - grid[0] // P3 - P1
            val wantedVectorOneTwo = targetOfLight2 - targetOfLight1
            val wantedVectorOneThree = targetOfLight3 - targetOfLight1

            if (vectorOneTwo == wantedVectorOneTwo
                && vectorOneThree == wantedVectorOneThree) {
                wantedOrientation = grid
            }
        }

        // calculate translation
        val translation = targetOfLight1 - wantedOrientation[0]
        val result = wantedOrientation[3] + translation

        return result
    }

    private fun placeLightsInGrid(lights: Map<Int, Set<Int>>): Map<Int, Point> {
        val firstCorner = lights
            .filterValues { it.size == 2 }
            .keys
            .first()

        val grid: MutableMap<Int, Point> = mutableMapOf()
        var row = walkEdge(firstCorner, lights)
        row.forEachIndexed { x, light -> grid[light] = Point(x, 0) }

        for (y in 1 until row.size) {
            // all neighbours above and beside are placed, so the only unplaced one lies directly below
            row = row.map { light -> lights.getValue(light).single { it !in grid } }
            row.forEachIndexed { x, light -> grid[light] = Point(x, y) }
        }
        return grid
    }

    private fun walkEdge(corner: Int, lights: Map<Int, Set<Int>>): List<Int> {
        // picking either neighbour of the corner is fine: a mirrored grid gets fixed by the orientation step
        val edge = mutableListOf(corner, lights.getValue(corner).first())
        while (lights.getValue(edge.last()).size != 2) {
            val previous = edge[edge.size - 2]
            edge += lights.getValue(edge.last()).single { it != previous && lights.getValue(it).size < 4 }
        }
        return edge
    }
}
