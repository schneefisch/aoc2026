package aoc

object Day04 : Day {
    override fun part1(input: String): Int = input
        .lines()
        .sumOf { line -> minimumInstructions(line) }

    override fun part2(input: String): Int = TODO()

    fun minimumInstructions(barcode: String): Int {
        val occurringColors = barcode.filter { ch -> ch != '?' }
            .toSet()

        // case '????', here is a random color instruction enough, like 'rrrr'
        if (occurringColors.isEmpty()) return 1

        // k = number of instructions
        // k(min) = number of occurring colors
        // stop when k == barcode length, then the minimum is already the length
        if (occurringColors.size == barcode.length) return occurringColors.size

        // check which is the smallest working k
        for (k in occurringColors.size..<barcode.length) {
            val slots: MutableList<Char?> = MutableList(k) { null }
            barcode.forEachIndexed { j, ch ->
                if (ch == '?') return@forEachIndexed

                // reduced position
                val pos = j % k

                // check if there already exists a color at this index
                if (slots[pos] == null) {
                    slots[pos] = ch
                } else if (slots[pos] == ch) {
                    return@forEachIndexed
                } else {
                    // conflict, the slot is filled by another character.
                    // increase k
                    continue
                }
            }
            // println("barcode: $barcode")
            // println("slots: $slots")

            // barcode check went through successfully
            return k
        }

        return barcode.length
    }
}
