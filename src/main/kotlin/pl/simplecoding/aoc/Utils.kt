package pl.simplecoding.aoc

import kotlin.io.path.Path
import kotlin.io.path.exists
import kotlin.io.path.readLines
import kotlin.io.path.readText
import kotlin.time.measureTimedValue

private fun inputPath(day: Int) = Path("src/main/resources/inputs/Day%02d.txt".format(day)).also {
    require(it.exists()) { "No input for day $day – run ./fetch.sh $day" }
}

fun readInput(day: Int): List<String> = inputPath(day).readLines().dropLastWhile { it.isEmpty() }

fun readInputText(day: Int): String = inputPath(day).readText().trimEnd()

fun Any?.println() = println(this)

/** Runs [block] and prints its result together with execution time. */
fun <T> timed(label: String, block: () -> T): T {
    val (value, duration) = measureTimedValue(block)
    println("$label: $value  ($duration)")
    return value
}
