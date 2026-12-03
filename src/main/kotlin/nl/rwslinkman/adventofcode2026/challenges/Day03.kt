package nl.rwslinkman.adventofcode2026.challenges

import nl.rwslinkman.adventofcode2026.AdventChallenge
import nl.rwslinkman.adventofcode2026.Puzzle
import kotlin.math.abs

@Puzzle("day03/input.txt")
object Day03: AdventChallenge {

    override fun part1(inputString: String): Any {
        val treeCoordinates = parseTreeCoordinates(inputString)

        var squares = 0
        treeCoordinates.forEach { treeCoordinate ->
            val xNeighbours = treeCoordinates.filter {
                it.y == treeCoordinate.y && it.x > treeCoordinate.x
            }
            xNeighbours.forEach {
                val distance = abs(it.x - treeCoordinate.x)
                val rightTopCoord = Tree(treeCoordinate.x, treeCoordinate.y + distance)
                val rightBottomCoord = Tree(treeCoordinate.x + distance, treeCoordinate.y + distance)
                if(treeCoordinates.contains(rightTopCoord) && treeCoordinates.contains(rightBottomCoord)) {
                    squares++
                }
            }
        }

        return squares
    }

    override fun part2(inputString: String): Any {
        val treeCoordinates = parseTreeCoordinates(inputString)
        val maxY = treeCoordinates.maxOf { it.y }

        var squares = 0
        treeCoordinates.forEach { treeCoordinate ->
            val diagNeighbours = treeCoordinates.filter {
                it.y in (treeCoordinate.y..maxY) && it.x > treeCoordinate.x
            }
            diagNeighbours.forEach {
                val distanceA = abs(it.x - treeCoordinate.x)
                val distanceB = abs(it.y - treeCoordinate.y)

                val bottomRight = Tree(it.x - distanceB, it.y + distanceA)
                val bottomLeft = Tree(bottomRight.x - distanceA, bottomRight.y - distanceB)
                if(treeCoordinates.contains(bottomRight) && treeCoordinates.contains(bottomLeft)) {
                    squares++
                }
            }
        }
        return squares
    }

    private const val TREE = '#'

    private data class Tree(val x: Int, val y: Int)

    private fun parseTreeCoordinates(inputString: String): MutableList<Tree> {
        val grid = inputString.lines().map {
            it.toCharArray().toList()
        }
        val xMax = grid[0].lastIndex
        val yMax = grid.lastIndex

        val treeCoordinates = mutableListOf<Tree>()

        for (y in 0..yMax) {
            for (x in 0..xMax) {
                val pos = grid[y][x]
                if (pos == TREE) {
                    treeCoordinates.add(Tree(x, y))
                }
            }
        }
        return treeCoordinates
    }
}