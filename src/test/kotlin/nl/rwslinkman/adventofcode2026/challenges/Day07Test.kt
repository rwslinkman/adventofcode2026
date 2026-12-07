package nl.rwslinkman.adventofcode2026.challenges

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day07Test {

    @Test
    fun `example part 1`() {
        val exampleData =
            "A is at 10606,13707\n" +
            "B is +17,-161 from A\n" +
            "C is -91,+60 from D\n" +
            "E is at 10379,13888\n" +
            "G is +0,-0 from H\n" +
            "SHOVEL is between F and C\n" +
            "F is at 9960,13817\n" +
            "D is between E and B"

        val result = Day07.part1(exampleData)

        assertEquals("10185,13797", result)
    }
}