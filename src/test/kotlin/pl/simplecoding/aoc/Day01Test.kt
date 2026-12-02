package pl.simplecoding.aoc

import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day01Test {

    // Paste the example from the puzzle description and its expected answers.
    // Tests are skipped until the expected value is filled in.
    private val example = """
    57
    57
    55
    57
    76
    78
    57
    45
    43
    78
    43
    76
    43
    78
    57
    45
    57
    76
    43
    43
    76
    """.trimIndent()
    private val expectedPart1 = "186276"

    private val examplePart2 = example
    private val expectedPart2 = "193050"

    @Test
    fun `should solve part 1 for example`() {
        assumeTrue(expectedPart1.isNotBlank(), "Example for part 1 not filled in yet")
        assertEquals(expectedPart1, Day01.part1(example.lines()).toString())
    }

    @Test
    fun `should solve part 2 for example`() {
        assumeTrue(expectedPart2.isNotBlank(), "Example for part 2 not filled in yet")
        assertEquals(expectedPart2, Day01.part2(examplePart2.lines()).toString())
    }
}
