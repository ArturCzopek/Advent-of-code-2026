package pl.simplecoding.aoc

typealias ID = Int

object Day01 : Day(1) {

    override fun part1(input: List<String>): Any {
        return input.map { it.toInt() }
            .groupingBy { it }.eachCount()
            .entries.sortedByDescending { it.value }
            .take(3)
            .fold(1L) { acc, entry -> acc * entry.key }
    }

    override fun part2(input: List<String>): Any {
        TODO()
    }
}

fun main() = Day01.run()
