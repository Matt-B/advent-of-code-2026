package uk.co.mattbailey.adventofcode2026

class Day02 {

    val waypointSequence = "roygbv"

    fun solvePart1(input: List<String>): Int {
        var distance = 0
        var currentPosition = 'r'
        for(step in input.first().toCharArray()) {
            var travelled = waypointSequence.indexOf(step) - waypointSequence.indexOf(currentPosition)
            if(travelled < 1) {
                travelled += waypointSequence.length
            }
            currentPosition = step
            distance += travelled
        }
        return distance
    }

    fun solvePart2(input: List<String>): Int {
        var distance = 0
        var currentPosition = 'r'
        val remainingMoves = input.first().toCharArray().toMutableList()
        while (remainingMoves.isNotEmpty()) {
            val nextPosition = getBestNextMove(remainingMoves, currentPosition)
            var travelled = waypointSequence.indexOf(nextPosition) - waypointSequence.indexOf(currentPosition)
            if(travelled < 1) {
                travelled += waypointSequence.length
            }
            currentPosition = nextPosition
            remainingMoves.removeAt(remainingMoves.indexOf(nextPosition))
            distance += travelled
        }
        return distance
    }

    fun getDistanceToNextPosition(currentPosition: Char, nextPosition: Char): Int {
        var distance = waypointSequence.indexOf(nextPosition) - waypointSequence.indexOf(currentPosition)
        if(distance < 1) {
            distance += waypointSequence.length
        }
        return distance
    }

    fun getBestNextMove(remainingMoves: List<Char>, currentPosition: Char): Char {
        return remainingMoves.toMutableSet().map {
            it to getDistanceToNextPosition(currentPosition, it)
        }.sortedByDescending { it.second }.first().first
    }
}