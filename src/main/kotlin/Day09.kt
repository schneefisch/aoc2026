package aoc

import aoc.Day09.Direction.DOWN
import aoc.Day09.Direction.LEFT
import aoc.Day09.Direction.RIGHT
import aoc.Day09.Direction.UP

object Day09 : Day {

    enum class Direction(val rowOffset: Int, val colOffset: Int) {
        UP(-1, 0),
        DOWN(1, 0),
        LEFT(0, -1),
        RIGHT(0, 1);

        val opposite: Direction
            get() = when (this) {
                UP -> DOWN
                DOWN -> UP
                LEFT -> RIGHT
                RIGHT -> LEFT
            }
    }

    enum class Tile(val symbol: Char, val directions: Set<Direction>, val printTime: Int) {
        OBSTRUCTION('#', emptySet(), 0),
        DAMAGED('.', emptySet(), 0),

        UP_DOWN('|', setOf(UP, DOWN), 2),
        LEFT_RIGHT('-', setOf(LEFT, RIGHT), 3),
        DOWN_RIGHT('F', setOf(DOWN, RIGHT), 5),
        LEFT_DOWN('7', setOf(LEFT, DOWN), 7),
        UP_RIGHT('L', setOf(UP, RIGHT), 11),
        LEFT_UP('J', setOf(LEFT, UP), 13);

        companion object {
            fun from(symbol: Char) = entries.first { it.symbol == symbol }
        }
    }

    override fun part1(input: String): Any {
        val mainboard = parseInput(input)

        fillEasyTiles(mainboard)
        printMainboard(mainboard)

        // calculate
        return calculatePrintTime(mainboard)
    }

    private fun fillEasyTiles(mainboard: List<MutableList<Tile>>) {
        var changes = 1
        while (changes > 0) {
            // reset changes
            changes = 0
            mainboard.forEachIndexed { y, row ->
                row.forEachIndexed { x, tile ->
                    if (tile != Tile.DAMAGED) return@forEachIndexed

                    // check surrounding
                    // if only two sides are free, we can fill it
                    val newTile = deriveConnection(y, x, mainboard)
                    if (newTile != tile) {
                        changes++
                        mainboard[y][x] = newTile
                    }
                }
            }
        }
    }

    private fun parseInput(input: String): List<MutableList<Tile>> = input.lines()
        .map { line ->
            line.map { Tile.from(it) }
                .toMutableList()
        }

    private fun calculatePrintTime(mainboard: List<List<Tile>>): Long = mainboard.withIndex()
        .sumOf { (y, row) ->
            row.withIndex()
                .sumOf { (x, tile) ->
                    tile.printTime * (1 + y + x * 1000L)
                }
        }

    fun printMainboard(mainboard: List<MutableList<Tile>>) {
        println("\nmainboard: \n")
        mainboard.forEach { line ->
            line.forEach { print(it.symbol) }
            print("\n")
        }
    }

    fun deriveConnection(y: Int, x: Int, mainboard: List<MutableList<Tile>>): Tile {
        val possibleDirections = setOf(UP, DOWN, LEFT, RIGHT)
            .mapNotNull { direction ->
                val neighbour = mainboard.getOrNull(y + direction.rowOffset)?.getOrNull(x + direction.colOffset)
                if (neighbour != null
                    && neighbour != Tile.OBSTRUCTION
                    && (neighbour.directions.contains(direction.opposite)
                            || neighbour == Tile.DAMAGED)
                ) {
                    // check if they are matching
                    return@mapNotNull direction
                }
                return@mapNotNull null
            }
        // get neighbor tiles that are not damaged
        val connectedDirections = possibleDirections.filter { direction ->
            mainboard[y + direction.rowOffset][x + direction.colOffset] != Tile.DAMAGED
        }
        return if (possibleDirections.size == 2) {
            Tile.entries.first { it.directions.containsAll(possibleDirections) }
        } else if (connectedDirections.size == 2) {
            Tile.entries.first { it.directions.containsAll(connectedDirections) }
        } else {
            // otherwise return current value
            mainboard[y][x]
        }
    }

    override fun part2(input: String): Any {
        val mainboard = parseInput(input)

        fillEasyTiles(mainboard)
        // ????

        return calculatePrintTime(mainboard)
    }
}
