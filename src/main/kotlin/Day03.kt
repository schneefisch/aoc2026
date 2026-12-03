package aoc

import aoc.shared.Point

object Day03 : Day {

    private var map = listOf<String>()

    override fun part1(input: String): Int {
        map = input.lines()

        var squares = 0

        // gehe durch jede Zeile
        map.forEachIndexed { y, line ->
            // last row, then skip
            if (y == map.size - 1) {
                return@forEachIndexed
            }

            line.forEachIndexed { x, ch ->
                // if last-col, then skip
                if (x == line.length - 1) {
                    return@forEachIndexed
                }

                // when I find a tree
                if (ch == '#') {
                    // I need to check all other trees to the right side

                    for (pos in x + 1..<line.length) {
                        val field = line[pos]
                        if (field == '#') {
                            // get distance:
                            val distance = pos - x
                            val bottomLeft = Pair(x, y + distance)
                            val bottomRight = Pair(x + distance, y + distance)
                            if (hasSymbol('#', bottomLeft) && hasSymbol('#', bottomRight)) {
                                squares++
                                println("square: topLeft=(x=$x, y=$y) distance=$distance bottomLeft=$bottomLeft bottomRight=$bottomRight")
                            }
                        }
                    }
                }
            }
        }

        return squares
    }

    override fun part2(input: String): Int {
        val trees = parseTrees(input)
        return trees.sumOf { a ->
            trees.count { b ->
                val offset = (b - a).rotate()
                a != b && a + offset in trees && b + offset in trees
            }
        } / 4
    }

    private fun parseTrees(input: String): Set<Point> = buildSet {
        input.lines()
            .forEachIndexed { y, line ->
                line.forEachIndexed { x, ch ->
                    if (ch == '#') add(Point(x, y))
                }
            }
    }

    fun hasSymbol(search: Char, coordinates: Pair<Int, Int>): Boolean {
        val x = coordinates.first
        val y = coordinates.second
        // first check if in bounds
        if (y >= map.size ||
            x >= map[0].length
        ) {
            return false
        }

        // get value of field
        val field = map[y][x]
        return field == search
    }
}
