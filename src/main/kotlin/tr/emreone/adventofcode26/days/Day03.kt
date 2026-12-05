package tr.emreone.adventofcode26.days

import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.Day
import kotlin.math.min

class Day03 : Day(
    3,
    2026,
    "Foggy Forest",
    session = Resources.resourceAsString("session.cookie")
) {

    override fun part1(): Int {
        assert(inputAsList.isNotEmpty(), { "map is empty" })
        assert(inputAsList.size == inputAsList.first().length, { "Map is not quadratic" })
        val size = inputAsList.size

        val indices = inputAsList.mapIndexedNotNull { y, line ->
            val lines = line.mapIndexedNotNull { x, c ->
                if (c == '#') {
                    x to y
                } else {
                    null
                }
            }
            lines.ifEmpty {
                null
            }
        }.flatten()

        val numberOfSquares = (0 until size).sumOf { y ->
            (0 until size).sumOf { x ->
                val maxLength = min(size - x, size - y)
                // println("Checking $x $y with $maxLength")

                (1 until maxLength).count { c ->
                    (x to y) in indices
                            && (x + c to y) in indices
                            && (x + c to y + c) in indices
                            && (x to y + c) in indices
                }
            }
        }

        return numberOfSquares
    }

    override fun part2(): Long {
        return 0
    }

}
