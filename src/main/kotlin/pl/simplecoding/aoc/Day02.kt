package pl.simplecoding.aoc

object Day02 : Day(2) {

    private const val COLORS = "roygbv"

    override fun part1(input: List<String>): Any =
        ("r" + input.first()).zipWithNext(::jump).sum()

    private fun jump(from: Char, to: Char): Int {
        val diff = index(to) - index(from)
        return (diff - 1).mod(COLORS.length) + 1
    }

    private fun index(color: Char) =
        COLORS.indexOf(color).also { require(it >= 0) { "Unknown color: '$color'" } }

    override fun part2(input: List<String>): Any {
        val line = input.first()
        val colors = line.toSet().sortedByDescending { jump('r', it) }

        val repeats = (line.length - colors.size) * COLORS.length
        val transitions = colors.zipWithNext(::jump).sum()
        val start = if ('r' in colors) COLORS.length else 0

        return repeats + transitions + start
    }
}

fun main() = Day02.run()
