package aoc

import kotlin.collections.map

object Day10 : Day {
    enum class Tile(val symbol: Char) {
        CHRYSTAL('#'),
        PATH('.'),
        ROBOT('@'),
        SHELTER('S');

        companion object {
            fun from(symbol: Char) = entries.first { it.symbol == symbol }
        }
    }

    private data class Point(val x: Int, val y: Int) {
        fun neighbours() = listOf(
            Point(x, y - 1), // up
            Point(x, y + 1), // down
            Point(x - 1, y), // left
            Point(x + 1, y) // right
        )
    }

    override fun part1(input: String) = parseFields(input)
        .map { shortestWays(it).toLong() }
        .reduce { acc, steps -> acc * steps }

    private fun shortestWays(field: List<List<Tile>>): Int {
        // first, find all robots
        val robots: MutableList<Point> = mutableListOf()
        field.forEachIndexed { y, row ->
            row.forEachIndexed { x, tile ->
                if (tile == Tile.ROBOT) robots.add(Point(x, y))
            }
        }

        return robots.sumOf { shortestDistanceToShelter(it, field) }
    }

    private fun shortestDistanceToShelter(start: Point, field: List<List<Tile>>): Int {
        val fifo: ArrayDeque<Pair<Point, Int>> = ArrayDeque(setOf(Pair(start, 0)))
        val visited: MutableSet<Point> = mutableSetOf()
        while (fifo.isNotEmpty()) {
            val (point, dist) = fifo.removeFirst()
            point.neighbours()
                .filter { (x, y) ->
                    // take only tiles that are inside the field
                    y in field.indices && x in field[y].indices
                }
                .filter { (x, y) ->
                    val tile = field[y][x]
                    tile != Tile.CHRYSTAL
                            && tile != Tile.ROBOT
                }
                .filter { visited.add(it) }
                .forEach {
                    val tile = field[it.y][it.x]
                    if (tile == Tile.SHELTER) {
                        println("found shelter at dist: ${dist + 1}")
                        return dist + 1
                    }
                    fifo.add(Pair(it, dist + 1))
                }
        }

        throw IllegalStateException("Could not find shortest distance to shelter")
    }

    private fun parseFields(input: String) = input.split("\n\n")
        .map { field ->
            field.lines()
                .map { line ->
                    line.map { Tile.from(it) }
                }
        }

    override fun part2(input: String): Any = TODO()
}
