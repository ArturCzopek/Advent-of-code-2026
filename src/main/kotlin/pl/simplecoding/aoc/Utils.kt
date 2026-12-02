package pl.simplecoding.aoc

import kotlin.io.path.Path
import kotlin.io.path.exists
import kotlin.io.path.readLines
import kotlin.time.measureTimedValue

fun readInput(day: Int): List<String> =
    Path("src/main/resources/inputs/Day%02d.txt".format(day))
        .also { require(it.exists()) { "No input for day $day – run ./fetch.sh $day" } }
        .readLines()
        .dropLastWhile { it.isEmpty() }

fun <T> timed(label: String, block: () -> T): T {
    val (value, duration) = measureTimedValue(block)
    println("$label: $value  ($duration)")
    return value
}