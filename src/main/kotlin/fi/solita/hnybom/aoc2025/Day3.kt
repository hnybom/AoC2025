package fi.solita.hnybom.fi.solita.hnybom.aoc2025

import fi.solita.hnybom.aoc2025.common.Common
import kotlin.math.abs
import kotlin.math.floor

class Day3 {

    data class Accumulator(val acc: String, val currentLargest: Pair<Int, Int>)

    private val input = Common.readInput(3, false).readLines()

    tailrec fun firstIndexOfLargest(currentLargest : Pair<Int, Int>, remaining: String, index: Int, howManyNeededAfter : Int) : Pair<Int, Int> {

        if (remaining.length <= howManyNeededAfter) return currentLargest
        val next = remaining.first().digitToInt()
        return if(next > currentLargest.second) {
            firstIndexOfLargest(index to next, remaining.drop(1), index + 1, howManyNeededAfter)
        }
        else firstIndexOfLargest(currentLargest, remaining.drop(1), index + 1, howManyNeededAfter)
    }

    private fun fundMaxValue(string: String, digits: Int): Accumulator =
        (1..digits).fold(Accumulator("", -1 to string.first().digitToInt())) { acc, point ->
            val startIndex = acc.currentLargest.first + 1
            val remaining = string.drop(startIndex)
            val next = firstIndexOfLargest(
                startIndex to remaining.first().digitToInt(),
                remaining,
                startIndex,
                digits - point
            )
            Accumulator(acc.acc + next.second.toString(), next)
        }

    fun solvePart1(): Long {
        val largest = input.map { fundMaxValue(it, 2) }
        return largest.sumOf { it.acc.toLong() }
    }

    fun solvePart2(): Long {
        val largest = input.map { fundMaxValue(it, 12) }
        return largest.sumOf { it.acc.toLong() }
    }

}

fun main(args: Array<String>) {
    println("Day 3: ${Day3().solvePart1()}")
    println("Day 3 part 2: ${Day3().solvePart2()}")
}