package aoc

object Day01 : Day {
    override fun part1(input: String) = topBoxes(input, compareByDescending { (_, occ) -> occ })

    override fun part2(input: String) = topBoxes(input, compareBy { (_, occ) -> occ })

    private fun topBoxes(input: String, order: Comparator<Map.Entry<Int, Int>>): Int = input.lines()
        .map(String::toInt)
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedWith(order)
        .take(3)
        .map { it.key }
        .reduce(Math::multiplyExact)
}
