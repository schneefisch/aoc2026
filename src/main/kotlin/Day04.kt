package aoc

object Day04 : Day {
    override fun part1(input: String): Int = input
        .lines()
        .sumOf(::minimumInstructions)

    override fun part2(input: String): Int = input
        .replace("\n", "")
        .let(::minimumInstructions)

    fun minimumInstructions(barcode: String): Int {
        val occurringColors = barcode.filter { ch -> ch != '?' }
            .toSet()

        // case '????', here is a random color instruction enough, like 'rrrr'
        if (occurringColors.isEmpty()) return 1

        // k = number of instructions
        // k(min) = number of occurring colors
        // check which is the smallest working k
        for (k in occurringColors.size..<barcode.length) {
            val slots: MutableList<Char?> = MutableList(k) { null }
            barcode.forEachIndexed { j, ch ->
                if (ch == '?') return@forEachIndexed

                // reduced position
                val pos = j % k

                // check if there already exists a color at this index
                when (slots[pos]) {
                    null -> slots[pos] = ch // slot not taken, fill it with the current character
                    ch -> {} // character is identical, that's fine, do nothing
                    else -> continue // another character fills the slot, break foreach and increase k
                }
            }

            // barcode check went through successfully
            return k
        }

        return barcode.length
    }
}
