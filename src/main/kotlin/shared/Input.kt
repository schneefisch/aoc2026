package aoc.shared

import kotlin.io.path.Path
import kotlin.io.path.exists
import kotlin.io.path.readText

fun readInput(day: Int, example: Boolean = false): String {
    val path = Path(if (example) "examples" else "inputs", "day%02d.txt".format(day))
    require(path.exists()) { "Missing input file: $path" }
    val text = path.readText().trimEnd('\n')
    require(text.isNotBlank()) { "Input file is empty: $path" }
    return text
}
