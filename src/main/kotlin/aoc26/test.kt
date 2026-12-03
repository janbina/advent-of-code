package aoc26

import solveDay
import kotlin.system.measureTimeMillis

fun main() {
    val expectedResults = mapOf(
        1 to (60660620L to 506810304L),
        2 to (3660L to 6067L),
        3 to (371L to 1907L),
    )

    println("Running tests")

    val time = measureTimeMillis {
        for (day in 1..expectedResults.size) {
            val result = solveDay(day = day, year = 2026, print = false)
            val expected = expectedResults[day]

            check(expected == result) {
                "Failed for day $day: Expected $expected but got $result"
            }
        }
    }

    println("All tests passed in $time ms.")
}
