package aoc

object Day01 : Day {
    override fun part1(input: String): Int = groupedInput(input)
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .reduce(Int::times)

    private fun groupedInput(input: String): Set<Map.Entry<Int, Int>> = input.lines()
            .map(String::toInt)
            .groupingBy { it }
            .eachCount()
            .entries

    override fun part2(input: String): Any = groupedInput(input)
        .sortedBy { it.value }
        .take(3)
        .map { it.key }
        .reduce(Int::times)
}
