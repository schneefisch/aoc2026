#!/usr/bin/env bash
# Creates the skeleton for day N: solution, test, and empty input/example files. Never overwrites.
set -euo pipefail

if [[ $# -ne 1 || ! $1 =~ ^[0-9]+$ ]]; then
  echo "Usage: $0 <day>" >&2
  exit 1
fi

day=$((10#$1))
nn=$(printf '%02d' "$day")
cd "$(dirname "$0")/.."
mkdir -p inputs examples

write_if_missing() {
  if [[ -e $1 ]]; then
    echo "exists, skipped: $1"
  else
    cat >"$1"
    echo "created: $1"
  fi
}

write_if_missing "src/main/kotlin/Day$nn.kt" <<EOF
package aoc

object Day$nn : Day {
    override fun part1(input: String): Any = TODO()

    override fun part2(input: String): Any = TODO()
}
EOF

write_if_missing "src/test/kotlin/Day${nn}Test.kt" <<EOF
package aoc

import aoc.shared.assertAnswer
import aoc.shared.readInput
import kotlin.test.Test

class Day${nn}Test {
    @Test
    fun \`part 1 example\`() {
        assertAnswer(expected = null, actual = Day$nn.part1(readInput($day, example = true)))
    }

    @Test
    fun \`part 1\`() {
        assertAnswer(expected = null, actual = Day$nn.part1(readInput($day)))
    }

    @Test
    fun \`part 2 example\`() {
        assertAnswer(expected = null, actual = Day$nn.part2(readInput($day, example = true)))
    }

    @Test
    fun \`part 2\`() {
        assertAnswer(expected = null, actual = Day$nn.part2(readInput($day)))
    }
}
EOF

write_if_missing "inputs/day$nn.txt" </dev/null
write_if_missing "examples/day$nn.txt" </dev/null

echo
echo "Next: register the day in src/main/kotlin/Main.kt:  $day to Day$nn,"
