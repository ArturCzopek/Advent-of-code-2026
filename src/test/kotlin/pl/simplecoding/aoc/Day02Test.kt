package pl.simplecoding.aoc

import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day02Test {

    // Paste the example from the puzzle description and its expected answers.
    // Tests are skipped until the expected value is filled in.
    private val example1a = """
    roygbv
    """.trimIndent()
    private val example1b= """
    vbgyor
    """.trimIndent()
    private val example1c = """
    vvvvvv
    """.trimIndent()
    private val expectedPart1a = 11
    private val expectedPart1b = 30
    private val expectedPart1c = 35

    private val example2a = """
    vrvbvg
    """.trimIndent()
    private val example2b= """
    groovyyoyo
    """.trimIndent()
    private val example2c = """
    roygbvroygbvroygbv
    """.trimIndent()
    private val expectedPart2a = 33
    private val expectedPart2b = 55
    private val expectedPart2c = 103

    @Test
    fun `should solve part 1 for example`() {
        assertEquals(expectedPart1a, Day02.part1(example1a.lines()))
        assertEquals(expectedPart1b, Day02.part1(example1b.lines()))
        assertEquals(expectedPart1c, Day02.part1(example1c.lines()))
    }

    @Test
    fun `should solve part 2 for example`() {
        assertEquals(expectedPart2a, Day02.part2(example2a.lines()))
        assertEquals(expectedPart2b, Day02.part2(example2b.lines()))
        assertEquals(expectedPart2c, Day02.part2(example2c.lines()))
    }
}
