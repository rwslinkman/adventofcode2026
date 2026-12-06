package nl.rwslinkman.adventofcode2026.challenges

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day05Test {

    @Test
    fun `example part 1`() {
        val exampleData = "[9] [*9] [/2] [1->9] [oct] [bksp]"

        val result = Day05.part1(exampleData)

        assertEquals(4268, result)
    }

    @Test
    fun `example part 2`() {
        val exampleData = "[9] [*9] [/2] [1->9] [oct] [bksp]"

        val result = Day05.part2(exampleData)

        assertEquals(35332647, result)
    }
}