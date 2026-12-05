package uk.co.mattbailey.adventofcode2026

class Day03 {
    fun solvePart1(input: List<String>): Int {
        val grid: List<List<Char>> = input.map { it.toCharArray().toList() }
        var numberOfSquares = 0
        grid.forEachIndexed { rowIndex, chars ->
            chars.forEachIndexed { colIndex, ch ->
                if (ch == '#') {
                    var topRightCorner = Pair(rowIndex, colIndex + 1)
                    var bottomRightCorner = Pair(rowIndex + 1, colIndex + 1)
                    var bottomLeftCorner = Pair(rowIndex + 1, colIndex)
                    while(topRightCorner.second < grid[rowIndex].size && bottomRightCorner.first < grid.size) {
                        if(
                            grid[topRightCorner.first][bottomRightCorner.second] == '#' &&
                            grid[bottomRightCorner.first][bottomRightCorner.second] == '#' &&
                            grid[bottomLeftCorner.first][bottomLeftCorner.second] == '#'
                        ) { numberOfSquares ++ }
                        topRightCorner = Pair(topRightCorner.first, topRightCorner.second + 1)
                        bottomRightCorner = Pair(bottomRightCorner.first + 1, bottomRightCorner.second + 1)
                        bottomLeftCorner = Pair(bottomLeftCorner.first + 1, bottomLeftCorner.second)
                    }
                }
            }
        }
        return numberOfSquares
    }

    fun solvePart2(input: List<String>): Int {
        val grid: List<List<Char>> = input.map { it.toCharArray().toList() }
        var numberOfSquares = 0
        val trees = mutableListOf<Pair<Int, Int>>()
        grid.forEachIndexed { rowIndex, chars ->
            chars.forEachIndexed { colIndex, ch ->
                if (ch == '#') {
                    trees.add(Pair(rowIndex, colIndex))
                }
            }
        }
        for(p in trees) {
            for(q in trees) {
                if(q != p) {
                    val offset = Pair(q.first - p.first, q.second - p.second)
                    val turnedOffset = Pair(offset.second, -offset.first)
                    val bottomLeftCorner = Pair(
                        p.first + turnedOffset.first,
                        p.second + turnedOffset.second
                    )
                    val bottomRightCorner = Pair(
                        q.first + turnedOffset.first,
                        q.second + turnedOffset.second
                    )
                    if (isThereATreeHere(grid, bottomRightCorner) && isThereATreeHere(grid, bottomLeftCorner)) {
                        numberOfSquares ++
                    }
                }
            }
        }
        return numberOfSquares / 4
    }

    fun isThereATreeHere(grid: List<List<Char>>, coords: Pair<Int, Int>): Boolean {
        return try {
            grid[coords.first][coords.second] == '#'
        } catch (e: IndexOutOfBoundsException) {
            false
        }
    }
}