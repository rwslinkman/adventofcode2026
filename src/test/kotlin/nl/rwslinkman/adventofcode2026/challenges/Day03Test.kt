package nl.rwslinkman.adventofcode2026.challenges

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day03Test {

    @Test
    fun `example part 1-1`() {
        val exampleData =
            "#...#\n" +
            ".....\n" +
            ".....\n" +
            ".....\n" +
            "#...#"

        val result = Day03.part1(exampleData)

        assertEquals(1, result)
    }

    @Test
    fun `example part 1-2`() {
        val exampleData =
            ".#..#\n" +
            ".....\n" +
            ".....\n" +
            ".#..#\n" +
            "....."

        val result = Day03.part1(exampleData)

        assertEquals(1, result)
    }

    @Test
    fun `example part 1-3`() {
        val exampleData =
            ".....\n" +
            ".....\n" +
            ".##..\n" +
            ".##..\n" +
            "....."

        val result = Day03.part1(exampleData)

        assertEquals(1, result)
    }

    @Test
    fun `example part 1-4`() {
        val exampleData =
            "#.###\n" +
            ".##.#\n" +
            "##.##\n" +
            ".#.#.\n" +
            ".##.#"

        val result = Day03.part1(exampleData)

        assertEquals(1, result)
    }

    @Test
    fun `example part 1-5`() {
        val exampleData =
            "#..#\n" +
            ".##.\n" +
            ".##.\n" +
            "#..#"

        val result = Day03.part1(exampleData)

        assertEquals(2, result)
    }

    @Test
    fun `example part 1-6`() {
        val exampleData =
            "#...#\n" +
            ".....\n" +
            "..#.#\n" +
            ".....\n" +
            "#.#.#"

        val result = Day03.part1(exampleData)

        assertEquals(2, result)
    }

    @Test
    fun `example part 1-7`() {
        val exampleData =
            "#...#..\n" +
            ".......\n" +
            "..#...#\n" +
            ".......\n" +
            "#...#..\n" +
            ".......\n" +
            "..#...#"

        val result = Day03.part1(exampleData)

        assertEquals(2, result)
    }

    @Test
    fun `example part 1-8`() {
        val exampleData =
            ".##..\n" +
            ".##.#\n" +
            ".....\n" +
            "#.##.\n" +
            "..##."

        val result = Day03.part1(exampleData)

        assertEquals(2, result)
    }

    @Test
    fun `example part 1-9`() {
        val exampleData =
            "#.#.#\n" +
            ".....\n" +
            "#.#.#\n" +
            ".....\n" +
            "#.#.#"

        val result = Day03.part1(exampleData)

        assertEquals(5, result)
    }

    @Test
    fun `example part 1-10`() {
        val exampleData =
            "#####\n" +
            "#####\n" +
            "#####\n" +
            "#####\n" +
            "#####"

        val result = Day03.part1(exampleData)

        assertEquals(30, result)
    }

    @Test
    fun `example part 2-1`() {
        val exampleData =
            "#...#\n" +
            ".....\n" +
            ".....\n" +
            ".....\n" +
            "#...#"

        val result = Day03.part2(exampleData)

        assertEquals(1, result)
    }

    @Test
    fun `example part 2-2`() {
        val exampleData =
            ".#...\n" +
            "....#\n" +
            ".....\n" +
            "#....\n" +
            "...#."

        val result = Day03.part2(exampleData)

        assertEquals(1, result)
    }

    @Test
    fun `example part 2-3`() {
        val exampleData =
            "..#..\n" +
            ".....\n" +
            "#...#\n" +
            ".....\n" +
            "..#.."

        val result = Day03.part2(exampleData)

        assertEquals(1, result)
    }

    @Test
    fun `example part 2-4`() {
        val exampleData =
            "....#..\n" +
            ".......\n" +
            "#......\n" +
            ".......\n" +
            "......#\n" +
            ".......\n" +
            "..#...."

        val result = Day03.part2(exampleData)

        assertEquals(1, result)
    }

    @Test
    fun `example part 2-5`() {
        val exampleData =
            "#..#..#\n" +
            ".......\n" +
            ".......\n" +
            "#..#..#\n" +
            ".......\n" +
            ".......\n" +
            "#..#..#"

        val result = Day03.part2(exampleData)

        assertEquals(6, result)
    }

    @Test
    fun `example part 2-6`() {
        val exampleData =
            "..#....\n" +
            "....#..\n" +
            ".#....#\n" +
            "...#...\n" +
            "#....#.\n" +
            "..#....\n" +
            "....#.."

        val result = Day03.part2(exampleData)

        assertEquals(6, result)
    }

    @Test
    fun `example part 2-7`() {
        val exampleData =
            "#.###\n" +
            ".##.#\n" +
            "##.##\n" +
            ".#.#.\n" +
            ".##.#"

        val result = Day03.part2(exampleData)

        assertEquals(5, result)
    }

    @Test
    fun `example part 2-8`() {
        val exampleData =
            "#######\n" +
            "#######\n" +
            "#######\n" +
            "#######\n" +
            "#######\n" +
            "#######\n" +
            "#######"

        val result = Day03.part2(exampleData)

        assertEquals(196, result)
    }
}