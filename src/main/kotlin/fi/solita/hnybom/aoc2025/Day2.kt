package fi.solita.hnybom.fi.solita.hnybom.aoc2025

import fi.solita.hnybom.aoc2025.common.Common
import kotlin.math.abs
import kotlin.math.floor

class Day2 {

    data class IdRange(val start: Long, val end: Long)

    private val input = Common.readInput(2, false).readLines().flatMap {
        it.split(",").map {
            val rangeSplit = it.split("-")
            if (rangeSplit.size != 2) throw IllegalArgumentException("Invalid input")
            IdRange(rangeSplit[0].toLong(), rangeSplit[1].toLong())
        }
    }

    fun isRepeated(pattern : String, remainingString: String): Boolean {
        if(remainingString.isEmpty()) return true
        if(pattern.length > remainingString.length) return false

        return if(remainingString.startsWith(pattern)) {
            isRepeated(pattern, remainingString.drop(pattern.length))
        } else false
    }

    fun isInvalidId(id : Long) : Boolean {
        val idStr = id.toString()
        return (1..<idStr.length).any { i ->
            val pattern = idStr.take(i )
            val isRepeated = isRepeated(pattern, idStr.drop(pattern.length))
            isRepeated
        }
    }

    fun isInvalidIdPair(id: Long) : Boolean {
        val idStr = id.toString()
        if (idStr.length % 2 != 0) return false
        val halfWay = idStr.length / 2
        val firstPart = idStr.take(halfWay)
        val secondPart = idStr.drop(halfWay)
        return firstPart == secondPart
    }

    fun solvePart1(): Long {
        val invalidIds = input.flatMap { range ->
            (range.start..range.end).filter { idx ->
                isInvalidIdPair(idx)
            }
        }

        return invalidIds.sumOf { it }

    }

    fun solvePart2(): Long {
        val invalidIds = input.flatMap { range ->
            (range.start..range.end).filter { idx ->
                isInvalidId(idx)
            }
        }

        return invalidIds.sumOf { it }

    }
}

fun main(args: Array<String>) {
    println("Day 2: ${Day2().solvePart1()}")
    println("Day 2 part 2: ${Day2().solvePart2()}")
}