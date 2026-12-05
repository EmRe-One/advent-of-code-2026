package tr.emreone.adventofcode26.days

import org.junit.jupiter.api.Test
import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.solve
import kotlin.test.assertEquals

fun main() {

    solve<Day04>(false) {
        Resources.resourceAsList("day04_example.txt")
            .joinToString("\n") part1 16 part2 29
    }

}
