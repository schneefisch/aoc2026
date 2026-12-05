package aoc

private const val maxValueForReachableNumbers = 9999

private const val maxButtonPresses = 3

object Day05 : Day {
    // Sum of
    // every number that they can reach
    // with at most three button presses
    override fun part1(input: String): Int {
        // split buttons by whitespace into a list of buttons
        val buttons = input.split(" ")

        // iterate through all combinations with length 0, 1, 2 and 3
        // 0 can be skipped, that's just the value 0

        // store all values in set, so each appears only once
        val reachable = mutableSetOf(0)
        collectReachableWithButtons(0, reachable, buttons, maxButtonPresses)

        return reachable.sum()
    }

    override fun part2(input: String): Int {
        val buttons = input.split(" ")
        val reachable = mutableSetOf(0)
        collectReachableUpTo(0, reachable, buttons, maxValueForReachableNumbers)
        return reachable.sum()
    }

    private fun collectReachableUpTo(current: Int, reachable: MutableSet<Int>, buttons: List<String>, maxValue: Int) {
        buttons.forEach { button ->
            val newValue = pressButton(current, button)
            if (newValue <= maxValue && reachable.add(newValue)) {
                collectReachableUpTo(newValue, reachable, buttons, maxValue)
            }
        }
    }

    private fun collectReachableWithButtons(current: Int, reachable: MutableSet<Int>, buttons: List<String>, pressesLeft: Int) {
        if (pressesLeft <= 0) return
        buttons.forEach { button ->
            val newValue = pressButton(current, button)
            reachable.add(newValue)
            collectReachableWithButtons(newValue, reachable, buttons, pressesLeft - 1)
        }
    }

    private val append = Regex("""\[(\d+)]""")
    private val multiply = Regex("""\[\*(\d+)]""")
    private val divide = Regex("""\[/(\d+)]""")
    private val replace = Regex("""\[(\d+)->(\d+)]""")
    private val octal = Regex("""\[oct]""")
    private val backspace = Regex("""\[bksp]""")

    internal fun pressButton(value: Int, button: String): Int {
        append.matchEntire(button)?.let { match ->
            val (nr) = match.destructured
            return "$value$nr".toInt()
        }
        multiply.matchEntire(button)?.let { match ->
            val (nr) = match.destructured
            return value * nr.toInt()
        }
        divide.matchEntire(button)?.let { match ->
            val (nr) = match.destructured
            return value / nr.toInt()
        }
        replace.matchEntire(button)?.let { match ->
            val (old, new) = match.destructured
            return value.toString().replace(old, new).toInt()
        }
        if (octal.matches(button)) return value.toString(8).toInt()
        if (backspace.matches(button)) return value / 10
        throw IllegalArgumentException("Button '$button' is not a valid operation")
    }
}
