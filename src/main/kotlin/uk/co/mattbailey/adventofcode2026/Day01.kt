package uk.co.mattbailey.adventofcode2026

class Day01 {
    fun solvePart1(input: List<String>): Int {
        val map = input.groupingBy { it.toInt() }.eachCount().toSortedMap()
        val sortedPairList = map.toList().sortedByDescending { it.second }
        val result = linkedMapOf(*sortedPairList.toTypedArray())
        return result.keys.take(3).reduce { acc, i -> acc * i }
    }

    fun solvePart2(input: List<String>): Int {
        val map = input.groupingBy { it.toInt() }.eachCount().toSortedMap()
        val sortedPairList = map.toList().sortedBy { it.second }
        val result = linkedMapOf(*sortedPairList.toTypedArray())
        return result.keys.take(3).reduce { acc, i -> acc * i }
    }
}