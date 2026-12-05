package uk.co.mattbailey.adventofcode2026

import java.io.File
import kotlin.test.Test

class Day03Test {

    private val exampleInputSingleSquare1 =
        listOf(
            "#...#",
            ".....",
            ".....",
            ".....",
            "#...#"
        )

    private val exampleInputSingleSquare2 =
        listOf(
            ".#..#",
            ".....",
            ".....",
            ".#..#",
            "....."
        )

    private val exampleInputSingleSquare3 =
        listOf(
            ".....",
            ".....",
            ".##..",
            ".##..",
            "....."
        )

    private val exampleInputSingleSquare4 =
        listOf(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#",
        )

    private val exampleInputDoubleSquare1 =
        listOf(
            "#..#",
            ".##.",
            ".##.",
            "#..#"
        )

    private val exampleInputDoubleSquare2 =
        listOf(
            "#...#",
            ".....",
            "..#.#",
            ".....",
            "#.#.#"
        )

    private val exampleInputDoubleSquare3 =
        listOf(
            "#...#..",
            ".......",
            "..#...#",
            ".......",
            "#...#..",
            ".......",
            "..#...#"
        )

    private val exampleInputDoubleSquare4 =
        listOf(
            ".##..",
            ".##.#",
            ".....",
            "#.##.",
            "..##."
        )

    private val exampleInputFiveSquares =
        listOf(
            "#.#.#",
            ".....",
            "#.#.#",
            ".....",
            "#.#.#"
        )

    private val exampleInputThirtySquares =
        listOf(
            "#####",
            "#####",
            "#####",
            "#####",
            "#####"
        )

    private val exampleInputPart2SingleSquare1 =
        listOf(
            "#...#",
            ".....",
            ".....",
            ".....",
            "#...#"
        )

    private val exampleInputPart2SingleSquare2 =
        listOf(
            ".#...",
            "....#",
            ".....",
            "#....",
            "...#."
        )

    private val exampleInputPart2SingleSquare3 =
        listOf(
            "..#..",
            ".....",
            "#...#",
            ".....",
            "..#.."
        )

    private val exampleInputPart2SingleSquare4 =
        listOf(
            "....#..",
            ".......",
            "#......",
            ".......",
            "......#",
            ".......",
            "..#...."
        )

    private val exampleInputPart2SixSquares1 =
        listOf(
            "#..#..#",
            ".......",
            ".......",
            "#..#..#",
            ".......",
            ".......",
            "#..#..#"
        )

    private val exampleInputPart2SixSquares2 =
        listOf(
            "..#....",
            "....#..",
            ".#....#",
            "...#...",
            "#....#.",
            "..#....",
            "....#.."
        )

    private val exampleInputPart2FiveSquares =
        listOf(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#"
        )

    private val exampleInputPart2196Squares =
        listOf(
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######"
        )

    @Test
    fun `Part 1 - Can solve provided example`() {
        assert(Day03().solvePart1(exampleInputSingleSquare1) == 1)
        assert(Day03().solvePart1(exampleInputSingleSquare2) == 1)
        assert(Day03().solvePart1(exampleInputSingleSquare3) == 1)
        assert(Day03().solvePart1(exampleInputSingleSquare4) == 1)
        assert(Day03().solvePart1(exampleInputDoubleSquare1) == 2)
        assert(Day03().solvePart1(exampleInputDoubleSquare2) == 2)
        assert(Day03().solvePart1(exampleInputDoubleSquare3) == 2)
        assert(Day03().solvePart1(exampleInputDoubleSquare4) == 2)
        assert(Day03().solvePart1(exampleInputFiveSquares) == 5)
        assert(Day03().solvePart1(exampleInputThirtySquares) == 30)
    }

    @Test
    fun `Part 1 - Can solve full exercise`() {
        val inputs = File("src/test/resources/day3.txt").readLines()
        val answer = Day03().solvePart1(inputs)
        assert(answer == 281)
    }

    @Test
    fun `Part 2 - Can solve provided example`() {
        assert(Day03().solvePart2(exampleInputPart2SingleSquare1) == 1)
        assert(Day03().solvePart2(exampleInputPart2SingleSquare2) == 1)
        assert(Day03().solvePart2(exampleInputPart2SingleSquare3) == 1)
        assert(Day03().solvePart2(exampleInputPart2SingleSquare4) == 1)
        assert(Day03().solvePart2(exampleInputPart2SixSquares1) == 6)
        assert(Day03().solvePart2(exampleInputPart2SixSquares2) == 6)
        assert(Day03().solvePart2(exampleInputPart2FiveSquares) == 5)
        assert(Day03().solvePart2(exampleInputPart2196Squares) == 196)
    }

    @Test
    fun `Part 2 - Can solve full exercise`() {
        val inputs = File("src/test/resources/day3.txt").readLines()
        val answer = Day03().solvePart2(inputs)
        assert(answer == 944)
    }
}