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

/** readInputAs(3) { it.ints() } -> each line parsed with [parse] */
fun <T> readInputAs(day: Int, parse: (String) -> T): List<T> = readInput(day).map(parse)

fun readInputText(day: Int): String = inputPath(day).readText().trimEnd()

fun Any?.println() = println(this)

/** Runs [block] and prints its result together with execution time. */
fun <T> timed(label: String, block: () -> T): T {
    val (value, duration) = measureTimedValue(block)
    println("$label: $value  ($duration)")
    return value
}

private val INT = Regex("-?\\d+")
private val UNSIGNED_INT = Regex("\\d+")

/** All numbers in a line: "Game 3: 12, -7" -> [3, 12, -7] */
fun String.ints(negative: Boolean = true): List<Int> =
    (if (negative) INT else UNSIGNED_INT).findAll(this).map { it.value.toInt() }.toList()

fun String.longs(negative: Boolean = true): List<Long> =
    (if (negative) INT else UNSIGNED_INT).findAll(this).map { it.value.toLong() }.toList()

/** Whole input as numbers, line by line */
fun List<String>.ints(negative: Boolean = true): List<List<Int>> = map { it.ints(negative) }

fun List<String>.longs(negative: Boolean = true): List<List<Long>> = map { it.longs(negative) }

/** Sections separated by blank lines */
fun List<String>.blocks(): List<List<String>> {
    val result = mutableListOf<MutableList<String>>(mutableListOf())
    for (line in this) {
        if (line.isBlank()) result.add(mutableListOf<String>()) else result.last().add(line)
    }
    return result.filter { it.isNotEmpty() }
}

/** Character grid: grid[y][x] */
fun List<String>.toGrid(): List<CharArray> = map { it.toCharArray() }

/** Single-digit grid, e.g. heightmaps: "0123" -> [0, 1, 2, 3] */
fun List<String>.toDigitGrid(): List<List<Int>> = map { line -> line.map { it.digitToInt() } }