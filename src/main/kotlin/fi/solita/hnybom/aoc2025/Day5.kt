package fi.solita.hnybom.fi.solita.hnybom.aoc2025

import fi.solita.hnybom.aoc2025.common.Common
import fi.solita.hnybom.aoc2025.common.Coordinate
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min

class Day5 {

    data class Range(val start: Long, val end: Long)

    private val input = Common.readInput(5, false).readLines()

    private val ranges = input.takeWhile { it.isNotBlank() }.map {
        val range = it.split("-")
        Range(range[0].toLong(), range[1].toLong())
    }

    private val ids = input.dropWhile { it.isNotBlank() }.drop(1).map { it.toLong() }

    private fun doRangesContainId(id : Long, ranges: List<Range>): Boolean {
        return ranges.find {
            (it.start..it.end).contains(id)
        } != null
    }

    private tailrec fun mergeOverlappingRange(observableRange: Range, overlappingRanges: List<Range>): List<Range> {
        val overlapping = overlappingRanges.find {
            (it.start <= observableRange.end && it.start >= observableRange.start) ||
                    (it.end >= observableRange.start && it.end <= observableRange.end)
        }

        if (overlapping == null) {
            return listOf(observableRange) + overlappingRanges
        }

        val newRange = Range(
            min(observableRange.start, overlapping.start),
            max(observableRange.end, overlapping.end))
        val newRanges = overlappingRanges - overlapping
        return mergeOverlappingRange(newRange, newRanges)

    }

    private fun mergeRanges(observableRanges: List<Range>, observeIndex: Int): List<Range> {
        if (observeIndex >= observableRanges.size) return observableRanges
        val newRange = mergeOverlappingRange(observableRanges[observeIndex],
            observableRanges.filterIndexed { index, _ -> index != observeIndex })
        return mergeRanges(newRange, observeIndex + 1)

    }

    fun solvePart1(): Long {
        return ids.count { doRangesContainId(it, ranges) }.toLong()
    }

    fun solvePart2(): Long {
        val uniqueRanges = mergeRanges(ranges, 0)
        return uniqueRanges.fold(0L) { acc, range ->
            acc + range.end - range.start + 1
        }

    }

}

fun main(args: Array<String>) {
    println("Day 5: ${Day5().solvePart1()}")
    println("Day 5 part 2: ${Day5().solvePart2()}")
}