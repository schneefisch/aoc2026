package aoc

private const val MAX_VALUE_FOR_RECHABLE_NUMBERS = 9999

private const val MAX_BUTTON_PRESSES = 3

object Day05 : Day {
    // Sum of
    // every number that they can reach
    // with at most three button presses
    override fun part1(input: String): Int {
        // split buttons by whitespace into a list of buttons
        val buttons = input.split(" ").map(::parseButton)

        // iterate through all combinations with length 0, 1, 2 and 3
        // 0 can be skipped, that's just the value 0

        // store all values in set, so each appears only once
        val reachable = mutableSetOf(0)
        collectReachableWithButtons(0, reachable, buttons, MAX_BUTTON_PRESSES)

        return reachable.sum()
    }

    override fun part2(input: String): Int {
        val buttons = input.split(" ").map(::parseButton)
        val reachable = mutableSetOf(0)
        collectReachableUpTo(0, reachable, buttons, MAX_VALUE_FOR_RECHABLE_NUMBERS)
        return reachable.sum()
    }

    private fun collectReachableUpTo(current: Int, reachable: MutableSet<Int>, buttons: List<Button>, maxValue: Int) {
        for (button in buttons) {
            val newValue = button.press(current)
            if (newValue <= maxValue && reachable.add(newValue)) {
                collectReachableUpTo(newValue, reachable, buttons, maxValue)
            }
        }
    }

    private fun collectReachableWithButtons(current: Int, reachable: MutableSet<Int>, buttons: List<Button>, pressesLeft: Int) {
        if (pressesLeft <= 0) return
        for (button in buttons) {
            val newValue = button.press(current)
            reachable.add(newValue)
            collectReachableWithButtons(newValue, reachable, buttons, pressesLeft - 1)
        }
    }

    internal sealed interface Button {
        fun press(value: Int): Int

        data class Append(val digits: String) : Button {
            override fun press(value: Int) = "$value$digits".toInt()
        }

        data class Multiply(val factor: Int) : Button {
            override fun press(value: Int) = value * factor
        }

        data class Divide(val divisor: Int) : Button {
            override fun press(value: Int) = value / divisor
        }

        data class Replace(val old: String, val new: String) : Button {
            override fun press(value: Int) = value.toString().replace(old, new).toInt()
        }

        data object Octal : Button {
            override fun press(value: Int) = value.toString(8).toInt()
        }

        data object Backspace : Button {
            override fun press(value: Int) = value / 10
        }
    }

    private val append = Regex("""\[(\d+)]""")
    private val multiply = Regex("""\[\*(\d+)]""")
    private val divide = Regex("""\[/(\d+)]""")
    private val replace = Regex("""\[(\d+)->(\d+)]""")

    internal fun parseButton(text: String): Button {
        append.matchEntire(text)?.destructured?.let { (digits) -> return Button.Append(digits) }
        multiply.matchEntire(text)?.destructured?.let { (factor) -> return Button.Multiply(factor.toInt()) }
        divide.matchEntire(text)?.destructured?.let { (divisor) -> return Button.Divide(divisor.toInt()) }
        replace.matchEntire(text)?.destructured?.let { (old, new) -> return Button.Replace(old, new) }
        return when (text) {
            "[oct]" -> Button.Octal
            "[bksp]" -> Button.Backspace
            else -> throw IllegalArgumentException("Button '$text' is not a valid operation")
        }
    }
}
