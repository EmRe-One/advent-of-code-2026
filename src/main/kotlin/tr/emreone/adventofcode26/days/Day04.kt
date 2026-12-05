package tr.emreone.adventofcode26.days

import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.Day

class Day04 : Day(
    4,
    2026,
    "Perilous Pier",
    session = Resources.resourceAsString("session.cookie")
) {
    override fun part1(): Int = inputAsList.sumOf(::shortestSequenceOfInstructions)

    override fun part2(): Long =
        shortestSequenceOfInstructions(inputAsList.joinToString("")).toLong()

    internal fun shortestSequenceOfInstructions(barcode: String): Int {
        for (period in 1 until barcode.length) {
            if (barcode.matchesPeriod(period)) return period
        }
        return barcode.length
    }

    private fun String.matchesPeriod(period: Int): Boolean {
        // Check only slots that occur at least twice in the printed barcode.
        for (offset in 0 until minOf(period, length - period)) {
            var knownColor = '?'
            for (index in offset until length step period) {
                val color = this[index]
                if (color == '?') continue
                if (knownColor != '?' && knownColor != color) return false
                knownColor = color
            }
        }
        return true
    }

}
