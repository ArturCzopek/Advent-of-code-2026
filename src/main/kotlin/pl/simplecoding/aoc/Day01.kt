package pl.simplecoding.aoc

typealias ID = Int

object Day01 : Day(1) {

    override fun part1(input: List<String>): Any {
        val numbers = input.map { it.toInt() }
        val appearances = mutableMapOf<ID, Int>()
        numbers.forEach { appearances[it] = appearances.getOrDefault(it, 0) + 1 }
        val top3AppearancesIds = appearances.toList()
            .sortedByDescending { (key, value) -> value }
            .filterIndexed { index, pair -> index < 3 }
            .map { it.first }

        return top3AppearancesIds.reduce { acc, i -> acc * i }
    }

    override fun part2(input: List<String>): Any {
        TODO()
    }
}

fun main() = Day01.run()
