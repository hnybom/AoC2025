package fi.solita.hnybom.aoc2025

import fi.solita.hnybom.aoc2025.common.Common
import kotlin.math.abs
import kotlin.math.floor

class Day1 {

    enum class DIRECTION {
        LEFT, RIGHT
    }
    data class DialEntry(val amount: Int, val direction: DIRECTION)
    data class Rotation(val current: Int, val sum: Int)


    private val input = Common.readInput(1, false).readLines()
        .map {
            val direction = when (it[0]) {
                'L' -> DIRECTION.LEFT
                'R' -> DIRECTION.RIGHT
                else -> throw IllegalArgumentException("Unknown direction")
            }

            val amount = it.substring(1).toInt()
            DialEntry(amount, direction)
        }

    fun solvePart1(): Int {
        val steps = input.fold(Rotation(50, 0)) { r, sp ->
            val spinned = when (sp.direction) {
                DIRECTION.LEFT -> (r.current - sp.amount) % 100
                DIRECTION.RIGHT -> (r.current + sp.amount) % 100
            }

            val newValue = if (spinned < 0) {
                100 + spinned
            } else spinned

            if (newValue == 0) Rotation(newValue, r.sum + 1)
            else Rotation(newValue, r.sum)

        }

        return steps.sum
    }

    fun solvePart2(): Int {

        val steps = input.fold(Rotation(50, 0)) { r, sp ->
            val spinnedTotal = when(sp.direction) {
                DIRECTION.LEFT -> {
                    r.current - sp.amount
                }
                DIRECTION.RIGHT -> {
                    r.current + sp.amount
                }
            }

            val spins = when (sp.direction) {
                DIRECTION.LEFT -> {
                    val offset = if(r.current == 0) 0 else 100 - r.current
                    floor(((offset) + sp.amount) / 100.0).toInt()
                }
                DIRECTION.RIGHT -> {
                   floor(spinnedTotal / 100.0).toInt()
                }
            }

            val spinned = spinnedTotal % 100
            val newValue = if (spinned < 0) {
                100 + spinned
            } else spinned

            Rotation(newValue, r.sum + spins)
        }
        return steps.sum
    }
}

fun main(args: Array<String>) {
    println("Day 1: ${Day1().solvePart1()}")
    println("Day 1 part 2: ${Day1().solvePart2()}")
}