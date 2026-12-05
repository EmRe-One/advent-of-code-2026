package tr.emreone.adventofcode26.days

import tr.emreone.adventofcode26.days.Day01
import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.solve

fun main() {

    solve<Day01>(false) {
        Resources.resourceAsList("day01_example.txt")
            .joinToString("\n") part1 186276 part2 193050
    }

}
