package uk.co.mattbailey.adventofcode2026

import java.io.File
import kotlin.test.Test

class Day02Test {
    private val part1ExampleInput1 = listOf("obbvb")
    private val part1ExampleInput2 = listOf("roygbv")
    private val part1ExampleInput3 = listOf("vbgyor")
    private val part1ExampleInput4 = listOf("vvvvvv")

    private val part2ExampleInput1 = listOf("rybryb")
    private val part2ExampleInput2 = listOf("vrvbvg")
    private val part2ExampleInput3 = listOf("groovyyoyo")
    private val part2ExampleInput4 = listOf("roygbvroygbvroygbv")

    @Test
    fun `Part 1 - Can solve provided example`() {
        assert(Day02().solvePart1(part1ExampleInput1) == 16)
        assert(Day02().solvePart1(part1ExampleInput2) == 11)
        assert(Day02().solvePart1(part1ExampleInput3) == 30)
        assert(Day02().solvePart1(part1ExampleInput4) == 35)
    }

    @Test
    fun `Part 1 - Can solve full exercise`() {
        val inputs = File("src/test/resources/day2.txt").readLines()
        val answer = Day02().solvePart1(inputs)
        println(answer)
    }

    @Test
    fun `Part 2 - Can solve provided example`() {
        assert(Day02().solvePart2(part2ExampleInput1) == 32)
        assert(Day02().solvePart2(part2ExampleInput2) == 33)
        assert(Day02().solvePart2(part2ExampleInput3) == 55)
        assert(Day02().solvePart2(part2ExampleInput4) == 103)
    }

    @Test
    fun `Part 2 - Can solve full exercise`() {
        val inputs = File("src/test/resources/day2.txt").readLines()
        val answer = Day02().solvePart2(inputs)
        assert(answer == 5845)
    }
}