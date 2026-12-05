package tr.emreone.adventofcode26.days

import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.Day

private const val WAYPOINTS = "roygbv"

class Day02 : Day(
    2,
    2026,
    "Fulminating Farmland",
    session = Resources.resourceAsString("session.cookie")
) {
    override fun part1(): Int = countSteps(inputAsString)

    override fun part2(): Int = maximizeSteps(inputAsString)

    internal fun countSteps(program: String): Int {
        var position = 0
        var distance = 0
        for (color in program) {
            val next = waypointIndex(color)
            val difference = next - position
            distance += if (difference > 0) difference else difference + WAYPOINTS.length
            position = next
        }
        return distance
    }

    internal fun maximizeSteps(program: String): Int {
        // Each move loses its backward distance from a full lap. The total loss must
        // reach the farthest required color in reverse, and visiting colors in that
        // order (with duplicates together) attains that bound.
        val loss = program.maxOfOrNull { color ->
            (WAYPOINTS.length - waypointIndex(color)) % WAYPOINTS.length
        } ?: 0
        return program.length * WAYPOINTS.length - loss
    }

    private fun waypointIndex(color: Char): Int {
        val index = WAYPOINTS.indexOf(color)
        require(index >= 0) { "Unknown waypoint color: '$color'" }
        return index
    }

}
