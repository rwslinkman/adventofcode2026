package nl.rwslinkman.adventofcode2026.challenges

import nl.rwslinkman.adventofcode2026.AdventChallenge
import nl.rwslinkman.adventofcode2026.Puzzle

@Puzzle("day02/input.txt")
object Day02: AdventChallenge {

    // infinite repeat until instructions empty
    private const val pattern = "roygbv"

    override fun part1(inputString: String): Any {
        val waypoints = inputString.toCharArray().toMutableList()
        var area = pattern + pattern

        var steps = 0
        area = area.substring(1)
        while(waypoints.isNotEmpty()) {
            val next = waypoints.removeFirst()
            val nextPos = area.indexOfFirst { it == next }

            steps += nextPos + 1
            area = area.substring(nextPos + 1)
            if(area.length < pattern.length) {
                area += pattern
            }
        }
        return steps
    }

    override fun part2(inputString: String): Any {
        val waypoints = inputString.toCharArray().toMutableList()
        val pattern = "oygbvr".reversed()

        val groupCounts = waypoints.groupingBy { it }.eachCount()
        var sortedWaypoints = ""
        pattern.forEach { wp ->
            repeat(groupCounts[wp] ?: 0) {
                sortedWaypoints += wp.toString()
            }
        }
        return part1(sortedWaypoints)
    }
}