package nl.rwslinkman.adventofcode2026.challenges

import nl.rwslinkman.adventofcode2026.AdventChallenge
import nl.rwslinkman.adventofcode2026.Puzzle

@Puzzle("day04/input.txt")
object Day04 : AdventChallenge {

    override fun part1(inputString: String): Any {
        val barcodes = inputString.lines()
        return barcodes.sumOf { barcode ->
            var result = 0
            for (barcodeLength in 1..barcode.lastIndex) {
                var pos = 0
                val match = MutableList(barcodeLength) { '0' } // blank copy
                var ok = true
                while (pos < barcode.length && ok) {
                    val color = barcode[pos]
                    if (color != '?') {
                        val colorMatch = match[pos % barcodeLength]
                        if (colorMatch == '0' || colorMatch == color) {
                            match[pos % barcodeLength] = color
                        } else {
                            ok = false
                        }
                    }
                    pos++
                }
                if (ok) {
                    result += barcodeLength
                    break
                }
            }
            result
        }
    }

    override fun part2(inputString: String): Any {
        val oneLongBarcode = inputString.replace("\n", "").trim()
        return part1(oneLongBarcode)
    }
}