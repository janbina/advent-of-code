package aoc26

import Day
import solveDay
import utils.Point2D
import utils.getOrNull
import utils.positions
import java.io.BufferedReader

fun main() { solveDay(3, 2026) }

class Day03(
    input: BufferedReader,
) : Day<Long, Long> {

    typealias Forest = Array<Array<Char>>

    private val forest: Forest = input.readLines().map { it.toCharArray().toTypedArray() }.toTypedArray()

    private fun Forest.isTree(p: Point2D): Boolean {
        return getOrNull(p) == '#'
    }

    private fun Forest.isTreeSquare(topLeft: Point2D, topRight: Point2D): Boolean {
        require(topRight.x > topLeft.x && topRight.y >= topLeft.y) {
            "Invalid points, topRight has to be right of and below or same level as topLeft"
        }
        val xdiff = topRight.x - topLeft.x
        val yDiff = topRight.y - topLeft.y
        return isTree(topLeft)
                && isTree(topRight)
                && isTree(Point2D(x = topRight.x - yDiff, y = topRight.y + xdiff))
                && isTree(Point2D(x = topLeft.x - yDiff, y = topLeft.y + xdiff))
    }

    override fun part1(): Long {
        return forest.positions().sumOf { topLeft ->
            ((topLeft.x + 1)..(forest[topLeft.y].lastIndex)).count { rightX ->
                forest.isTreeSquare(topLeft, Point2D(x = rightX, y = topLeft.y))
            }
        }.toLong()
    }

    override fun part2(): Long {
        return forest.positions().sumOf { topLeft ->
            (topLeft.y..forest.lastIndex).sumOf { y ->
                ((topLeft.x + 1)..(forest[topLeft.y].lastIndex)).count { x ->
                    forest.isTreeSquare(topLeft, Point2D(x = x, y = y))
                }
            }
        }.toLong()
    }
}
