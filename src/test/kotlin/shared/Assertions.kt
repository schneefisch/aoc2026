package aoc.shared

import kotlin.test.assertEquals
import kotlin.test.assertNotNull

// Compares as strings because answers are typed Any: 11 (Int) and 11L (Long) must match.
// A null expectation fails and shows the actual answer, so a new test reveals what to submit.
fun assertAnswer(expected: Any?, actual: Any) {
    assertNotNull(expected, "No expected answer yet, actual: $actual")
    assertEquals(expected.toString(), actual.toString())
}
