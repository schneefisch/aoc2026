package aoc

import aoc.shared.readInput
import kotlin.system.exitProcess
import kotlin.time.measureTimedValue

private val days: Map<Int, Day> = mapOf(
    1 to Day01,
)

private const val USAGE = "Usage: ./gradlew run --args=\"<day> [--example]\""

fun main(args: Array<String>) {
    if (args.size !in 1..2) fail(USAGE)
    val dayNumber = args[0].toIntOrNull() ?: fail(USAGE)
    val example = when (args.getOrNull(1)) {
        null -> false
        "--example" -> true
        else -> fail(USAGE)
    }
    val day = days[dayNumber] ?: fail("Day $dayNumber is not registered in Main.kt")
    val input = try {
        readInput(dayNumber, example)
    } catch (e: IllegalArgumentException) {
        fail(e.message.orEmpty())
    }

    println("Day $dayNumber" + if (example) " (example)" else "")
    runPart(1) { day.part1(input) }
    runPart(2) { day.part2(input) }
}

private fun runPart(part: Int, solve: () -> Any) {
    try {
        val (answer, duration) = measureTimedValue(solve)
        println("  Part $part: $answer ($duration)")
    } catch (e: NotImplementedError) {
        println("  Part $part: not implemented")
    }
}

private fun fail(message: String): Nothing {
    System.err.println(message)
    exitProcess(1)
}
