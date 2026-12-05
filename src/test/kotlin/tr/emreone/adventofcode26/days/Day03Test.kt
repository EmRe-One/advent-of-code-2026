package tr.emreone.adventofcode26.days

import org.junit.jupiter.api.Test
import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.solve
import kotlin.test.assertEquals

fun main() {

    solve<Day03>(false) {
        Resources.resourceAsList("day03_example.txt")
            .joinToString("\n") part1 1 part2 5
    }

}
