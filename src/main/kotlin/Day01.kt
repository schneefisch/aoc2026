package aoc

object Day01 : Day {
    override fun part1(input: String): Int = topBoxes(input, compareByDescending { it.value }, 3)

    override fun part2(input: String): Any = topBoxes(input, compareBy { it.value }, 3)

    private fun topBoxes(input: String, order: Comparator<Map.Entry<Int, Int>>, topX: Int): Int = input.lines()
        .map(String::toInt)
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedWith(order)
        .take(topX)
        .map { it.key }
        .reduce(Int::times)
}
