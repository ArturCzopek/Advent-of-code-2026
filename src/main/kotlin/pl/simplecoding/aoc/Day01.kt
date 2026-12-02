package pl.simplecoding.aoc

typealias ID = Int

object Day01 : Day(1) {

    private fun countsOf(input: List<String>) =
        input.map { it.toInt() }.groupingBy { it }.eachCount().entries

    private fun Collection<Map.Entry<Int, Int>>.productOfIds() =
        fold(1L) { acc, entry -> acc * entry.key }

    override fun part1(input: List<String>) =
        countsOf(input).sortedByDescending { it.value }.take(3).productOfIds()

    override fun part2(input: List<String>) =
        countsOf(input).sortedBy { it.value }.take(3).productOfIds()
}

fun main() = Day01.run()
