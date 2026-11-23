# Advent of Code 2026 in Kotlin

Plain Kotlin (stdlib + JDK). The only external dependency is `kotlin-test`, in test scope.
Requires a local JDK 25; Gradle comes via the wrapper.

## Workflow per day

```bash
scripts/new-day.sh 2          # creates Day02.kt, Day02Test.kt, inputs/day02.txt, examples/day02.txt
```

1. Register the day in `src/main/kotlin/Main.kt` (`2 to Day02,`).
2. Paste the example into `examples/day02.txt` and your input into `inputs/day02.txt`.
3. Put the expected example answer into `Day02Test` (`expected = null` fails and shows the actual value).
4. Solve until `./gradlew test --tests Day02Test` passes the example test.
5. Get the answer, submit it, then lock it in as the expected value of the `part 1` test.
6. Repeat for part 2.

## Commands

```bash
./gradlew run --args="2"            # both parts on inputs/day02.txt, with durations
./gradlew run --args="2 --example"  # both parts on examples/day02.txt
./gradlew test                      # all days
./gradlew test --tests Day02Test    # one day
```

## Layout

| Path | Content |
|------|---------|
| `src/main/kotlin/` | `Main.kt` (runner + day registry), `Day.kt` (contract), `DayNN.kt` |
| `src/main/kotlin/shared/` | Helpers used across days (`readInput`, …) |
| `src/test/kotlin/` | `DayNNTest.kt`, `shared/` test helpers (`assertAnswer`) |
| `inputs/`, `examples/` | `dayNN.txt`, gitignored: puzzle inputs and text must not be redistributed |
| `scripts/new-day.sh` | Skeleton generator |
