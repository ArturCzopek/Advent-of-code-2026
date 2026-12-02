package pl.simplecoding.aoc

import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day02Test {

    // Paste the example from the puzzle description and its expected answers.
    // Tests are skipped until the expected value is filled in.
    private val examplea = """
    roygbv
    """.trimIndent()
    private val exampleb= """
    vbgyor
    """.trimIndent()
    private val examplec = """
    vvvvvv
    """.trimIndent()
    private val expectedPart1a = "11"
    private val expectedPart1b = "30"
    private val expectedPart1c = "35"

    private val examplePart2 = examplea
    private val expectedPart2 = ""

    @Test
    fun `should solve part 1 for example`() {
        assumeTrue(expectedPart1a.isNotBlank(), "Example for part 1a not filled in yet")
        assumeTrue(expectedPart1b.isNotBlank(), "Example for part 1b not filled in yet")
        assumeTrue(expectedPart1c.isNotBlank(), "Example for part 1c not filled in yet")
        assertEquals(expectedPart1a, Day02.part1(examplea.lines()).toString())
        assertEquals(expectedPart1b, Day02.part1(exampleb.lines()).toString())
        assertEquals(expectedPart1c, Day02.part1(examplec.lines()).toString())
    }

    @Test
    fun `should solve part 2 for example`() {
        assumeTrue(expectedPart2.isNotBlank(), "Example for part 2 not filled in yet")
        assertEquals(expectedPart2, Day02.part2(examplePart2.lines()).toString())
    }
}
