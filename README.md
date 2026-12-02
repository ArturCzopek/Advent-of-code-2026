# Advent of Code 2026

My [Advent of Code](https://adventofcode.com/2026) solutions (2026 edition – 12 puzzles).

All solutions written in `Kotlin`, without AI assistance.

## Structure

```
src/main/kotlin/pl/simplecoding/aoc/
  Day.kt          base class: part1 / part2 + run()
  Day01.kt..12    one object per day
  Main.kt         runs one day or all days with an input
  Utils.kt        readInput, println, timed
src/test/kotlin/pl/simplecoding/aoc/
  Day01Test.kt..  example-based tests (skipped until filled in)
src/main/resources/inputs/   puzzle inputs (gitignored)
fetch.sh          downloads the input for a day
```

## Daily workflow

1. Save the session cookie once (adventofcode.com → DevTools → Cookies → `session`):
   ```
   echo "<cookie>" > .aoc-session
   ```
2. Fetch the input: `./fetch.sh 3`
3. Paste the example and expected answer into `Day03Test.kt`, run
   `./gradlew test --tests '*Day03*'`
4. Implement `part1` / `part2` in `Day03.kt`
5. Run on the real input: `./gradlew run --args="3"` (or `main` in `Day03.kt` from the IDE)

`./gradlew run` without arguments runs every day that has an input file.

Inputs and puzzle texts are not committed, as
[requested by the author](https://adventofcode.com/2026/about).
