package aoc

import aoc.shared.Point

object Day07 : Day {
    override fun part1(input: String): Point {
        val instructions = input.lines()
            .associate { line ->
                val split = line.split(" is ")
                Pair(split[0], split[1])
            }

        // start at "SHOVEL"
        return resolveInstruction(instructions, "SHOVEL")
    }

    private val atPos = Regex("""at (\d+),(\d+)""")
    private val betweenPos = Regex("""between ([A-Z]+) and ([A-Z]+)""")
    private val fromPos = Regex("""([+-]\d+),([+-]\d+) from ([A-Z]+)""")

    private fun resolveInstruction(
        instructions: Map<String, String>,
        key: String
    ): Point {
        val instruction = instructions.getValue(key)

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
                val a = resolveInstruction(instructions, pointA)
                val b = resolveInstruction(instructions, pointB)

                // calculate between position
                return a + (b - a) / 2
            }

        // from position, resolved recursively
        fromPos.matchEntire(instruction)
            ?.destructured
            ?.let { (fromX, fromY, pointA) ->
                val a = resolveInstruction(instructions, pointA)
                return a + Point(fromX.toInt(), fromY.toInt())
            }

        throw IllegalArgumentException("Invalid Instruction '$key': $instruction")
    }

    override fun part2(input: String): Any = TODO()
}
