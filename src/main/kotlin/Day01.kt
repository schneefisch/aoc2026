package aoc

object Day01 : Day {
    override fun part1(input: String): Int = input.lines()
        .map(String::toInt)
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .reduce(Int::times)

    override fun part2(input: String): Any = TODO()
}
