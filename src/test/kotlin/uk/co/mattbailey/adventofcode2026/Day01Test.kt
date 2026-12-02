package uk.co.mattbailey.adventofcode2026

import java.io.File
import kotlin.test.Test

class Day01Test {
    private val exampleInput =
        listOf(
            "57",
            "57",
            "55",
            "57",
            "76",
            "78",
            "57",
            "45",
            "43",
            "78",
            "43",
            "76",
            "43",
            "78",
            "57",
            "45",
            "57",
            "76",
            "43",
            "43",
            "76",
        )

    @Test
    fun `Part 1 - Can solve provided example`() {
        val answer = Day01().solvePart1(exampleInput)
        assert(answer == 186276)
    }

    @Test
    fun `Part 1 - Can solve full exercise`() {
        val inputs = File("src/test/resources/day1.txt").readLines()
        val answer = Day01().solvePart1(inputs)
        assert(answer == 689672100)
    }

    @Test
    fun `Part 2 - Can solve provided example`() {
        val answer = Day01().solvePart2(exampleInput)
        assert(answer == 193050)
    }

    @Test
    fun `Part 2 - Can solve full exercise`() {
        val inputs = File("src/test/resources/day1.txt").readLines()
        val answer = Day01().solvePart2(inputs)
        println(answer)
        assert(answer == -1)
    }
}