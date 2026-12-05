package aoc

import java.security.InvalidParameterException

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
        val sumSet: MutableSet<Int> = HashSet()
        calculation(0, sumSet, 3, buttons)

        // have a strategy that receives the button and the input value and calls the right calculation

        return sumSet.sum()
    }

    override fun part2(input: String): Int {
        val buttons = input.split(" ")
        val sumSet: MutableSet<Int> = HashSet()
        sumSet.add(0)
        calculationPart2(0, sumSet, buttons)
        return sumSet.sum()
    }

    fun calculationPart2(startVal: Int, sumSet: MutableSet<Int>, buttons: List<String>) {
        buttons.forEach { button ->
            val newValue = pressButton(startVal, button)
            if (newValue <= 9999 && sumSet.add(newValue)) {
                calculationPart2(newValue, sumSet, buttons)
            }
        }
    }

    // use iteration
    fun calculation(startVal: Int, sumSet: MutableSet<Int>, buttonsToPush: Int, buttons: List<String>) {
        // zwischensumme einspeichern
        sumSet.add(startVal)

        buttons.forEach { button ->
            val newValue = pressButton(startVal, button)

            if (buttonsToPush > 0) {
                calculation(newValue, sumSet, buttonsToPush-1, buttons)
            }
        }
    }

    val appendNr = Regex("""\[(\d+)]""")
    val multiplyNr = Regex("""\[\*(\d+)]""")
    val divideNr = Regex("""\[/(\d+)]""")
    val replaceOcc = Regex("""\[(\d+)->(\d+)]""")
    val octal = Regex("""\[oct]""")
    val backspace = Regex("""\[bksp]""")

    fun pressButton(value: Int, button: String): Int {
        appendNr.matchEntire(button)?.let { match ->
            val (nr) = match.destructured
            return "${value.toString()}$nr".toInt()
        }
        multiplyNr.matchEntire(button)?.let { match ->
            val (nr) = match.destructured
            return value * nr.toInt()
        }
        divideNr.matchEntire(button)?.let { match ->
            val (nr) = match.destructured
            return value / nr.toInt()
        }
        replaceOcc.matchEntire(button)?.let { match ->
            val (old, new) = match.destructured
            return value.toString().replace(old, new).toInt()
        }
        octal.matchEntire(button)?.let { _ ->
            return value.toString(8).toInt()
        }
        backspace.matchEntire(button)?.let { _ ->
            return value / 10
        }
        throw InvalidParameterException("Button '$button' is not a valid operation")
    }
}
