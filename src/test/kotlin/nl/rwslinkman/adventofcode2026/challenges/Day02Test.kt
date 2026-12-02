package nl.rwslinkman.adventofcode2026.challenges

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day02Test {

    @Test
    fun `example part 1`() {
        val exampleData = "obbvb"

        val result = Day02.part1(exampleData)

        assertEquals(16, result)
    }

    @Test
    fun `example part 1a`() {
        val exampleData = "roygbv"

        val result = Day02.part1(exampleData)

        assertEquals(11, result)
    }

    @Test
    fun `example part 1b`() {
        val exampleData = "vbgyor"

        val result = Day02.part1(exampleData)

        assertEquals(30, result)
    }

    @Test
    fun `example part 1c`() {
        val exampleData = "vvvvvv"

        val result = Day02.part1(exampleData)

        assertEquals(35, result)
    }

    @Test
    fun `example part 2`() {
        val exampleData = "rybryb"

        val result = Day02.part2(exampleData)

        assertEquals(32, result)
    }

    @Test
    fun `example part 2a`() {
        val exampleData = "vrvbvg"

        val result = Day02.part2(exampleData)

        assertEquals(33, result)
    }

    @Test
    fun `example part 2b`() {
        val exampleData = "groovyyoyo"

        val result = Day02.part2(exampleData)

        assertEquals(55, result)
    }

    @Test
    fun `example part 2c`() {
        val exampleData = "roygbvroygbvroygbv"

        val result = Day02.part2(exampleData)

        assertEquals(103, result)
    }
}