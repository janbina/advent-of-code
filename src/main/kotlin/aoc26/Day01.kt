package aoc26

import Day
import solveDay
import utils.product
import java.io.BufferedReader

fun main() { solveDay(1, 2026) }

class Day01(
    input: BufferedReader,
) : Day<Long, Long> {

    private val ids = input.readLines().map { it.toInt() }

    override fun part1(): Long {
        return ids.groupingBy { it }
            .eachCount()
            .toList()
            .sortedByDescending { it.second }
            .take(3)
            .map { it.first }
            .product()
    }

    override fun part2(): Long {
        return ids.groupingBy { it }
            .eachCount()
            .toList()
            .sortedBy { it.second }
            .take(3)
            .map { it.first }
            .product()
    }
}
