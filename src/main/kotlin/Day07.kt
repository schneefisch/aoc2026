package aoc

import aoc.shared.Point

object Day07 : Day {
    override fun part1(input: String): Point {
        val instructions = parseInstructions(input)

        // start at "SHOVEL"
        return execute(instructions, "SHOVEL")
    }

    private fun parseInstructions(input: String): Map<String, Command> {
        val instructions = input.lines()
            .associate { line ->
                val split = line.split(" is ")
                Pair(split[0], parse(split[0], split[1]))
            }
        return instructions
    }

    private val atPos = Regex("""at (\d+),(\d+)""")
    private val betweenPos = Regex("""between ([A-Z]+) and ([A-Z]+)""")
    private val fromPos = Regex("""([+-]\d+),([+-]\d+) from ([A-Z]+)""")

    private sealed interface Command {
        val key : String
        data class Get(override val key: String, val x: Int, val y: Int) : Command
        data class Between(override val key: String, val a: String, val b: String) : Command
        data class Move(override val key: String, val a: String, val dist: Point) : Command
    }

    private fun execute(commands: Map<String, Command>, name: String): Point =
        when (val command = commands.getValue(name)) {
            is Command.Get -> Point(command.x, command.y)
            is Command.Between -> {
                val a = execute(commands, command.a)
                val b = execute(commands, command.b)
                a + (b - a) / 2
            }

            is Command.Move -> execute(commands, command.a) + command.dist
        }

    private fun parse(key: String, command: String): Command =
        atPos.matchEntire(command)?.destructured?.let { (x, y) -> Command.Get(key, x.toInt(), y.toInt()) }
            ?: betweenPos.matchEntire(command)?.destructured?.let { (a, b) -> Command.Between(key, a, b) }
            ?: fromPos.matchEntire(command)?.destructured?.let { (x, y, a) -> Command.Move(key, a, Point(x.toInt(), y.toInt())) }
            ?: error("Invalid instruction: $command")

    // part 2 cannot use the same algorithm since it will be stuck at "HMVF"
    // "HMVF" is nowwhere defined as Key. instead I need a different approach
    override fun part2(input: String): Point {
        val commands = input.lines()
            // there are duplicate command lines, e.g. `MVRG`
            // this time, don't use "associate" but instead give a list
            // that doesn't overwrite keys
            .map {
                val split = it.split(" is ")
                parse(split[0], split[1])
            }


        return Point(0, 0)
    }
}
