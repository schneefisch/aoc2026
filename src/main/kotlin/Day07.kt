package aoc

import aoc.shared.Point

object Day07 : Day {
    override fun part1(input: String): Point {
        val instructions = input.lines()
            .associate { line ->
                val split = line.split(" is ")
                Pair(split[0], parse(split[1]))
            }

        // start at "SHOVEL"
        return execute(instructions, "SHOVEL")
    }

    private val atPos = Regex("""at (\d+),(\d+)""")
    private val betweenPos = Regex("""between ([A-Z]+) and ([A-Z]+)""")
    private val fromPos = Regex("""([+-]\d+),([+-]\d+) from ([A-Z]+)""")

    private sealed interface Command {
        data class Get(val x: Int, val y: Int) : Command
        data class Between(val a: String, val b: String) : Command
        data class Move(val a: String, val dist: Point) : Command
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

    private fun parse(command: String): Command =
        atPos.matchEntire(command)?.destructured?.let { (x, y) -> Command.Get(x.toInt(), y.toInt()) }
            ?: betweenPos.matchEntire(command)?.destructured?.let { (a, b) -> Command.Between(a, b) }
            ?: fromPos.matchEntire(command)?.destructured?.let { (x, y, a) -> Command.Move(a, Point(x.toInt(), y.toInt())) }
            ?: error("Invalid instruction: $command")

    override fun part2(input: String): Any = TODO()
}
