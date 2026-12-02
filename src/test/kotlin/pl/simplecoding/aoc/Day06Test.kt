package pl.simplecoding.aoc

import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day06Test {

    // Paste the example from the puzzle description and its expected answers.
    // Tests are skipped until the expected value is filled in.
    private val example = """

    """.trimIndent()
    private val expectedPart1 = ""

    private val examplePart2 = example
    private val expectedPart2 = ""

    @Test
    fun `should solve part 1 for example`() {
        assumeTrue(expectedPart1.isNotBlank(), "Example for part 1 not filled in yet")
        assertEquals(expectedPart1, Day06.part1(example.lines()).toString())
    }

    @Test
    fun `should solve part 2 for example`() {
        assumeTrue(expectedPart2.isNotBlank(), "Example for part 2 not filled in yet")
        assertEquals(expectedPart2, Day06.part2(examplePart2.lines()).toString())
    }
}
