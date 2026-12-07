package nl.rwslinkman.adventofcode2026.challenges

import com.microsoft.z3.Context
import com.microsoft.z3.Expr
import com.microsoft.z3.RatNum
import com.microsoft.z3.RealExpr
import com.microsoft.z3.Status
import nl.rwslinkman.adventofcode2026.AdventChallenge
import nl.rwslinkman.adventofcode2026.Puzzle

@Puzzle("day07/input.txt")
object Day07: AdventChallenge {

    override fun part1(inputString: String): Any {
        val lines = inputString.lines().toMutableList()

        val knownLocations = mutableMapOf<String, Coordinate>()
        while (lines.isNotEmpty()) {
            val nextLine = lines.removeFirst()
            val nextLineParts = nextLine.split(" ")
            val location = nextLineParts.first()

            var lineHandled = false
            if (nextLine.contains("is at")) {
                // extract coordinate
                val coordinateStr = nextLineParts.last()
                val coordinate = Coordinate(coordinateStr.split(",")[0].toLong(), coordinateStr.split(",")[1].toLong())
                knownLocations[location] = coordinate
                lineHandled = true
            } else if (nextLine.contains("from")) {
                // distance to next coordinate
                val refLocation = nextLineParts.last()
                if (knownLocations.containsKey(refLocation)) {
                    val distanceStr = nextLineParts[2]
                    val diffX = distanceStr.split(",")[0].toLong()
                    val diffY = distanceStr.split(",")[1].toLong()

                    val refCoord = knownLocations[refLocation]!!
                    val nextX = refCoord.x + diffX
                    val nextY = refCoord.y + diffY
                    knownLocations[location] = Coordinate(nextX, nextY)
                    lineHandled = true
                }
            } else if (nextLine.contains("between")) {
                // derive from 2 other coords (if known)
                val refLocation1 = nextLineParts[3]
                val refLocation2 = nextLineParts.last()
                if (knownLocations.containsKey(refLocation1) && knownLocations.containsKey(refLocation2)) {
                    // Can determine next coordinate
                    val refCoord1 = knownLocations[refLocation1]!!
                    val refCoord2 = knownLocations[refLocation2]!!
                    val diffX = (refCoord1.x + refCoord2.x) / 2
                    val diffY = (refCoord1.y + refCoord2.y) / 2

                    val nextCoord = Coordinate(diffX, diffY)
                    knownLocations[location] = nextCoord
                    lineHandled = true
                }
            }
            if (!lineHandled) {
                lines.add(nextLine)
            }

            if (knownLocations.containsKey("SHOVEL")) {
                val target = knownLocations["SHOVEL"]!!
                return "${target.x},${target.y}"
            }
        }
        return "unresolved"
    }

    private data class Coordinate(val x: Long, val y: Long)

    override fun part2(inputString: String): Any {
        val context = Context()
        val solver = context.mkOptimize()
        val z3Vars = mutableMapOf<String, Pair<RealExpr, RealExpr>>()

        inputString.lines().forEach { nextLine ->
            val nextLineParts = nextLine.split(" ")
            val location = nextLineParts.first()
            if (nextLine.contains("is at")) {
                //
                val coordinateStr = nextLineParts.last()
                val coordinateX = coordinateStr.split(",")[0].toLong()
                val coordinateY = coordinateStr.split(",")[1].toLong()

                z3Vars.putIfAbsent(location, Pair(context.mkRealConst("${location}_x"), context.mkRealConst("${location}_y")))
                val z3x = z3Vars[location]!!.first
                val z3y = z3Vars[location]!!.second

                solver.Add(context.mkEq(z3x, context.mkReal(coordinateX)))
                solver.Add(context.mkEq(z3y, context.mkReal(coordinateY)))

            } else if (nextLine.contains("from")) {
                //
                z3Vars.putIfAbsent(location, Pair(context.mkRealConst("${location}_x"), context.mkRealConst("${location}_y")))
                val z3x = z3Vars[location]!!.first
                val z3y = z3Vars[location]!!.second

                val refLocation = nextLineParts.last()
                z3Vars.putIfAbsent(refLocation, Pair(context.mkRealConst("${refLocation}_x"), context.mkRealConst("${refLocation}_y")))
                val z3xRef = z3Vars[refLocation]!!.first
                val z3yRef = z3Vars[refLocation]!!.second

                val distanceStr = nextLineParts[2]
                val diffX = distanceStr.split(",")[0].toLong()
                val diffY = distanceStr.split(",")[1].toLong()

                solver.Add(context.mkEq(z3x, context.mkAdd(z3xRef, context.mkReal(diffX))))
                solver.Add(context.mkEq(z3y, context.mkAdd(z3yRef, context.mkReal(diffY))))
            } else if (nextLine.contains("between")) {
                //
                z3Vars.putIfAbsent(location, Pair(context.mkRealConst("${location}_x"), context.mkRealConst("${location}_y")))
                val z3x = z3Vars[location]!!.first
                val z3y = z3Vars[location]!!.second

                val refLocation1 = nextLineParts[3]
                z3Vars.putIfAbsent(refLocation1, Pair(context.mkRealConst("${refLocation1}_x"), context.mkRealConst("${refLocation1}_y")))
                val z3RefX1 = z3Vars[refLocation1]!!.first
                val z3RefY1 = z3Vars[refLocation1]!!.second

                val refLocation2 = nextLineParts.last()
                z3Vars.putIfAbsent(refLocation2, Pair(context.mkRealConst("${refLocation2}_x"), context.mkRealConst("${refLocation2}_y")))
                val z3RefX2 = z3Vars[refLocation2]!!.first
                val z3RefY2 = z3Vars[refLocation2]!!.second

                val two = context.mkReal(2)
                solver.Add(context.mkEq(context.mkMul(z3x, two), context.mkAdd(z3RefX1, z3RefX2)))
                solver.Add(context.mkEq(context.mkMul(z3y, two), context.mkAdd(z3RefY1, z3RefY2)))
            }
        }

        val result = solver.Check()
        return if(result == Status.SATISFIABLE) {
            val model = solver.model
            val (z3Xx, z3Xy) = z3Vars["X"]!!
            val xCoordX = model.eval(z3Xx, true).toLong()
            val yCoordX = model.eval(z3Xy, true).toLong()
            "$xCoordX,$yCoordX"
        } else { "unresolved" }
    }

    fun Expr<*>.toLong(): Long {
        val me = this as RatNum
        return me.numerator.int64 / me.denominator.int64
    }
}
