package aoc.shared

data class Point(val x: Int, val y: Int) {
    operator fun plus(other: Point): Point = Point(x + other.x, y + other.y)

    operator fun minus(other: Point): Point = Point(x - other.x, y - other.y)

    operator fun div(other: Point): Point = Point(x / other.x, y / other.y)

    operator fun div(other: Int): Point = Point(x / other, y / other)

    operator fun times(other: Point): Point = Point(x * other.x, y * other.y)

    operator fun times(other: Int): Point = Point(x * other, y * other)

    fun rotate(): Point = Point(-y, x)

    // mirrors at the y-axis; combined with rotate() this covers all 8 orientations
    fun flip(): Point = Point(-x, y)
}
