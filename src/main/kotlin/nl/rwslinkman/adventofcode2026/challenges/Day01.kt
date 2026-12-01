package nl.rwslinkman.adventofcode2026.challenges

import nl.rwslinkman.adventofcode2026.AdventChallenge
import nl.rwslinkman.adventofcode2026.Puzzle

@Puzzle("day01/input.txt")
object Day01: AdventChallenge {

    private const val LEFT = 'L'
    private const val RIGHT = 'R'

    override fun part1(inputString: String): Any {
        val parts = inputString.lines().map { it.toLong() }
        val map = parts.groupingBy { it }.eachCount()

        val mostCommonThree = map.entries.sortedBy { it.value }.takeLast(3)

        return mostCommonThree.fold(1L) { acc, m -> acc * m.key }
    }

    override fun part2(inputString: String): Any {
        val parts = inputString.lines().map { it.toLong() }
        val map = parts.groupingBy { it }.eachCount()

        val leastCommonThree = map.entries.sortedBy { it.value }.take(3)

        return leastCommonThree.fold(1L) { acc, m -> acc * m.key }
    }
}