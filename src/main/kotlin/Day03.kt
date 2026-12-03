package aoc

import aoc.shared.Point

object Day03 : Day {

    override fun part1(input: String): Int {
        val trees = parseTrees(input)
        return trees.sumOf { a ->   // for each a: add up...
            trees.count { b ->      // ... how many b complete a square with a
                val side = b - a
                val offset = side.rotate()
                side.y == 0 && side.x > 0 && a + offset in trees && b + offset in trees
            }
        }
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
}
