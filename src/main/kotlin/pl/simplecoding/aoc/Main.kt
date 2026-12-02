package pl.simplecoding.aoc

import kotlin.io.path.Path
import kotlin.io.path.exists

val DAYS = listOf(
    Day01, Day02, Day03, Day04, Day05, Day06,
    Day07, Day08, Day09, Day10, Day11, Day12,
)

/**
 * ./gradlew run --args="3"  -> runs day 3
 * ./gradlew run             -> runs every day that has an input file
 */
fun main(args: Array<String>) {
    val selected = args.firstOrNull()?.toIntOrNull()

    if (selected != null) {
        val day = DAYS.find { it.number == selected } ?: error("No such day: $selected (1..${DAYS.size})")
        day.run()
        return
    }

    DAYS
        .filter { Path("src/main/resources/inputs/Day%02d.txt".format(it.number)).exists() }
        .forEach { it.run(); println() }
}
