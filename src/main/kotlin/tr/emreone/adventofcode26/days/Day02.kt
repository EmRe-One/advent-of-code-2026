package tr.emreone.adventofcode26.days

import tr.emreone.kotlin_utils.Resources
import tr.emreone.kotlin_utils.automation.Day

class Day02 : Day(
    2,
    2026,
    "Fulminating Farmland",
    session = Resources.resourceAsString("session.cookie")
) {
    // red (r),
    // orange (o),
    // yellow (y),
    // green (g),
    // blue (b),
    // and violet (v)
    val PATH = "roygbv"

    override fun part1(): Int {
        return countSteps(inputAsString)
    }

    override fun part2(): Int {
        return maximizeSteps(inputAsString)
    }

    fun nextStep(currentPosition: Int, nextPosition: Int): Int {
        return if (nextPosition == currentPosition) {
            PATH.length
        }
        else if (nextPosition < currentPosition) {
            PATH.length - currentPosition + nextPosition
        }
        else {
            nextPosition - currentPosition
        }
    }

    fun countSteps(program: String): Int {
        var currentPosition = 0
        var counter = 0

        for (step in program.chars()) {
            val nextPosition = PATH.indexOf(step.toChar())
            if (nextPosition == -1) {
                println("error")
                break
            }
            counter += nextStep(currentPosition, nextPosition)
            currentPosition = nextPosition
        }

        return counter
    }

    fun maximizeSteps(program: String): Int {
        var currentPosition = 0
        var counter = 0

        val groupedProgram = program
            .groupBy { it }
            .map { it.key to it.value.size }
            .toMap()

        // sort to -> R O Y G B V
        "rvbgyo".forEachIndexed { index, p ->
            if (groupedProgram.containsKey(p)) {
                val correctIndex = (PATH.length - PATH.indexOf(p)) % PATH.length
                val nextStep = PATH.length - (currentPosition + correctIndex)
                counter += nextStep + PATH.length * (groupedProgram[p]!! - 1)
                println("Next path: ${p}, first ${nextStep} and then ${groupedProgram[p]!! - 1} times ${PATH.length}")
                currentPosition = correctIndex
            }
        }

        return counter
    }

}
