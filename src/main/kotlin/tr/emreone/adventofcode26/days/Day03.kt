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
    private val forest by lazy { ForestSquares(inputAsList) }

    internal class ForestSquares(private val rows: List<String>) {
        init {
            val width = rows.firstOrNull()?.length ?: 0
            require(rows.all { it.length == width }) { "Forest rows must have equal width" }
        }

        private val treesByRow = rows.map { row -> row.indices.filter { row[it] == '#' }.toIntArray() }

        fun count(includeTilted: Boolean): Long {
            var squares = 0L
            for (y in treesByRow.indices) {
                for (x in treesByRow[y]) {
                    // Use the topmost corner (leftmost on ties) and its edge to the right.
                    // The rotated side moves left by dy, so dy cannot exceed x.
                    val lastRightY = if (includeTilted) min(y + x, rows.lastIndex - 1) else y
                    for (rightY in y..lastRightY) {
                        val candidates = treesByRow[rightY]
                        val match = candidates.binarySearch(x)
                        val firstRight = if (match >= 0) match + 1 else -match - 1
                        val dy = rightY - y
                        val maxDx = rows.lastIndex - rightY
                        for (i in firstRight until candidates.size) {
                            val rightX = candidates[i]
                            val dx = rightX - x
                            if (dx > maxDx) break
                            // Rotating (dx, dy) gives the offset (-dy, dx) to the other corners.
                            if (rows[y + dx][x - dy] == '#' && rows[rightY + dx][rightX - dy] == '#') {
                                squares++
                            }
                        }
                    }
                }
            }
            return squares
        }
    }

    override fun part1(): Long = forest.count(includeTilted = false)

    override fun part2(): Long = forest.count(includeTilted = true)
}
