package tr.emreone.adventofcode26.days

import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.Day

class Day01 : Day(
    1,
    2026,
    "Dusty Shed",
    session = Resources.resourceAsString("session.cookie")
) {

    override fun part1(): Int {
        return inputAsList
            .map { it.toInt() }
            .groupBy { it }
            .values
            .sortedByDescending { it.size }
            .take(3)
            .fold(1) { a, b -> a * b.first() }
    }

    override fun part2(): Int {
        return inputAsList
            .map { it.toInt() }
            .groupBy { it }
            .values
            .sortedBy { it.size }
            .take(3)
            .fold(1) { a, b -> a * b.first() }
    }
}
