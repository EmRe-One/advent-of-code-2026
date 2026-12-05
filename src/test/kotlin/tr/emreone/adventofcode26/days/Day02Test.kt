package tr.emreone.adventofcode26.days

import org.junit.jupiter.api.Test
import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.solve
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

fun main() {

    solve<Day02>(false) {
        Resources.resourceAsList("day02_example.txt")
            .joinToString("\n") part1 23 part2 103
    }

}
