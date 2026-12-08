package aoc

import aoc.shared.Point

object Day07 : Day {
    override fun part1(input: String): Point {
        val instructions = input.lines()
            .associate { line ->
                val split = line.split(" is ")
                Pair(split[0], split[1])
            }
        val key = "SHOVEL"

        val result = resolveInstruction(instructions, key)

        return result
    }

    private val atPos = Regex("""at (\d+),(\d+)""")
    private val betweenPos = Regex("""between ([A-Z]+) and ([A-Z]+)""")
    private val fromPos = Regex("""([+-]\d+),([+-]\d+) from ([A-Z]+)""")

    private fun resolveInstruction(
        instructions: Map<String, String>,
        key: String
    ): Point {
        val instruction = instructions.getValue(key)
        println("Instruction: $key = $instruction")

        // if we have a direct position, return
        atPos.matchEntire(instruction)
            ?.destructured
            ?.let { (xPos, yPos) ->
                return Point(xPos.toInt(), yPos.toInt())
            }

        //  between positions, call recursively
        betweenPos.matchEntire(instruction)
            ?.destructured
            ?.let { (pointA, pointB) ->
                require(pointA.isNotBlank()) { "PointA must not be blank in instruction $instruction" }
                require(pointB.isNotBlank()) { "PointB must not be blank in instruction $instruction" }

                val a = resolveInstruction(instructions, pointA)
                val b = resolveInstruction(instructions, pointB)

                // calculate between position
                return a + (b - a) / 2
            }

        // from position, resolved recursively
        fromPos.matchEntire(instruction)
            ?.destructured
            ?.let { (fromX, fromY, pointA) ->
                val x = fromX.toInt()
                val y = fromY.toInt()
                val a = resolveInstruction(instructions, pointA)
                return Point(a.x + x, a.y + y)
            }

        throw IllegalArgumentException("Invalid Instruction '$key': $instruction")
    }

    override fun part2(input: String): Any = TODO()
}
