package tr.emreone.adventofcode26.days

import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.Day

class Day04 : Day(
    4,
    2026,
    "Perilous Pier",
    session = Resources.resourceAsString("session.cookie")
) {

    // red (r),
    // orange (o),
    // yellow (y),
    // green (g),
    // blue (b),
    // and violet (v).
    val COLORS = "roygbv"

    fun shortestSequenceOfInstructions(barcode: String): Int {
        for (i in barcode.indices) {
            val extensionLength = if (barcode.length % (i + 1) == 0)
                0
            else {
                (barcode.length.div(i + 1) + 1) * (i + 1)
            }
            val codes = barcode
                .padEnd(extensionLength, '?')
                .windowed(i + 1, i + 1)


            val p = (0..i).all { j ->
                val chars = codes.map { it[j] }
                    .filter { it != '?' }
                    .groupBy { it }

                chars.keys.size <= 1
            }

            if (p) {
                return i + 1
            }
        }

        return barcode.length
    }

    override fun part1(): Int {
        val results = inputAsList.associateWith { barcode -> shortestSequenceOfInstructions(barcode) }

        return results.values.sum()
    }

    override fun part2(): Long {
        return 0
    }

}
