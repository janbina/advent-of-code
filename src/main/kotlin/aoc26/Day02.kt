package aoc26

import Day
import solveDay
import utils.getOrErr
import java.io.BufferedReader

fun main() { solveDay(2, 2026) }

class Day02(
    input: BufferedReader,
) : Day<Long, Long> {

    private val colors = "roygbv"
    private val startColor = 'r'
    private val program = input.readLines().first()

    private fun steps(from: Char, to: Char): Int {
        val i = colors.indexOf(from)
        val j = colors.indexOf(to)
        return if (j > i) {
            j - i
        } else {
            colors.length + j - i
        }
    }

    override fun part1(): Long {
        var steps = 0L
        for (i in program.indices) {
            val prev = if (i > 0) program[i - 1] else startColor
            val next = program[i]
            steps += steps(prev, next)
        }
        return steps
    }

    override fun part2(): Long {
        val counts = program.groupingBy { it }.eachCount().toMutableMap()
        var c = startColor
        var steps = 0L

        repeat(program.length) {
            val n = (colors.length downTo 1)
                .map { colors[(colors.indexOf(c) + it) % colors.length] }
                .first { (counts[it] ?: 0) > 0 }
            steps += steps(c, n)
            c = n
            counts[n] = counts.getOrErr(n) - 1
        }

        return steps
    }
}
