package pl.simplecoding.aoc

abstract class Day(val number: Int) {

    abstract fun part1(input: List<String>): Any

    abstract fun part2(input: List<String>): Any

    fun run() {
        println("--- Day %02d ---".format(number))
        val input = readInput(number)
        runPart("Part 1") { part1(input) }
        runPart("Part 2") { part2(input) }
    }

    private fun runPart(label: String, block: () -> Any) {
        try {
            timed(label, block)
        } catch (e: NotImplementedError) {
            println("$label: not solved yet")
        }
    }
}
