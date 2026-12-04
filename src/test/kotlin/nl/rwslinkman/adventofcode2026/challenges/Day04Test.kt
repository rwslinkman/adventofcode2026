package nl.rwslinkman.adventofcode2026.challenges

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day04Test {

    @Test
    fun `example part 1`() {
        val exampleData =
            "rgbrgbrgbr\n" +
            "?rv\n" +
            "o??v???y\n" +
            "??bg?v??\n" +
            "??b?????\n" +
            "???"

        val result = Day04.part1(exampleData)

        assertEquals(16, result)
    }

    @Test
    fun `example part 2`() {
        val exampleData =
            "rro??\n" +
            "?g\n" +
            "?g???\n" +
            "??r?????\n" +
            "??g?\n" +
            "??\n" +
            "yy?v?o\n" +
            "???v\n" +
            "b?g??\n" +
            "?y??v?or\n" +
            "????r?o\n" +
            "??\n" +
            "?????\n" +
            "?r??v?r"

        val result = Day04.part2(exampleData)

        assertEquals(16, result)
    }

}