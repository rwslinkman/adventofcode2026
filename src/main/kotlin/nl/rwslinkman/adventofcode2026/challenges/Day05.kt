package nl.rwslinkman.adventofcode2026.challenges

import nl.rwslinkman.adventofcode2026.AdventChallenge
import nl.rwslinkman.adventofcode2026.Puzzle

@Puzzle("day05/input.txt")
object Day05: AdventChallenge {

    override fun part1(inputString: String): Any {
        val buttons = inputString.split(" ").map {
            it.replace("[", "").replace("]", "")
        }

        val visited = mutableSetOf<State>()
        pressButtons("0", 3, visited, buttons)

        return visited.map { it.value.toInt() }.distinct().sum()
    }

    override fun part2(inputString: String): Any {
        val buttons = inputString.split(" ").map {
            it.replace("[", "").replace("]", "")
        }

        val visited = mutableSetOf<String>()
        pressUnlimitedNumbers("0", visited, buttons)

        return visited.sumOf { it.toInt() }
    }

    private fun pressButtons(current: String, iterationsRemaining: Int, knownNumbers: MutableSet<State>, buttons: List<String>) {
        if(iterationsRemaining < 0 || current.length > 4) {
            return
        }
        if(!knownNumbers.add(State(current, iterationsRemaining))) {
            return
        }
        buttons.forEach { button ->
            val nextDisplay = calculateNextDisplayState(current, button)
            pressButtons(nextDisplay, iterationsRemaining - 1, knownNumbers, buttons)
        }
    }

    private data class State(val value: String, val depth: Int)

    private fun calculateNextDisplayState(current: String, button: String): String {
        val firstDigit = button.first()
        return if(firstDigit.isDigit()) {
            if(button.length > 1 && button[1] == '-') {
                current.replace(firstDigit, button.last())
            } else {
                if(current == "0") {
                    button
                } else {
                    current + button
                }
            }
        }
        else when (firstDigit) {
            '*' -> (current.toInt() * button.last().digitToInt()).toString()
            '/' -> (current.toInt() / button.last().digitToInt()).toString()
            'o' -> "%o".format(current.toInt())
            else -> if(current.length == 1) {
                "0"
            } else {
                current.dropLast(1)
            }
        }
    }

    private fun pressUnlimitedNumbers(current: String, knownNumbers: MutableSet<String>, buttons: List<String>) {
        if(current.length > 4) {
            return
        }
        if(!knownNumbers.add(current)) {
            return
        }
        buttons.forEach { button ->
            val nextDisplay = calculateNextDisplayState(current, button)
            pressUnlimitedNumbers(nextDisplay, knownNumbers, buttons)
        }
    }
}