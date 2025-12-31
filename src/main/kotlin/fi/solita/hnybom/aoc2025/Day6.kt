package fi.solita.hnybom.fi.solita.hnybom.aoc2025

import fi.solita.hnybom.aoc2025.common.Common
import fi.solita.hnybom.aoc2025.common.Coordinate
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min

class Day6 {

    enum class OPERATIION{
        ADD, MULTIPLY
    }

    data class Equation(val numbers: List<Long>, val operator: OPERATIION)

    private val input = Common.readInput(6, false).readLines()

    val equations: List<Equation>
    val equations2: List<Equation>

    init {
        val numberLines = input.takeWhile {
            !it.trim().startsWith("+") && !it.trim().startsWith("*")
        }
        val numbers = Common.transpose(numberLines.map { str ->
            str.split(" ").filter { it.isNotBlank() }.map { it.trim().toLong() }
        })
        val operations = input.last().split(" ").filter { it.isNotBlank() }.map {
            when(it.trim()) {
                "+" -> OPERATIION.ADD
                "*" -> OPERATIION.MULTIPLY
                else -> throw IllegalArgumentException("Invalid operation: $it")
            }
        }
        equations = numbers.mapIndexed { index, equation ->
            Equation(equation, operations[index])
        }

        val numberLinesReversed = transposeString(numberLines.map { it.reversed() })
        equations2 = gatherEquations(numberLinesReversed, emptyList(), emptyList(), operations)

    }

    private fun gatherEquations(remaining: List<String>, currentNumbers : List<Long>,
                        acc: List<Equation>, operations: List<OPERATIION>): List<Equation> {
        val currentOperation = operations[operations.size - acc.size - 1]
        if (remaining.isEmpty()) return acc + Equation(currentNumbers, currentOperation)
        val next = remaining.first()

        return if (next.isBlank()) {
            gatherEquations(
                remaining.drop(1),
                emptyList(),
                acc + Equation(currentNumbers, currentOperation),
                operations
            )
        } else {
            gatherEquations(remaining.drop(1), currentNumbers + next.trim().toLong(), acc, operations)
        }

    }

    private fun transposeString(matrix: List<String>): List<String> {
        if (matrix.isEmpty() || matrix[0].isEmpty()) {
            return emptyList()
        }

        val colCount = matrix[0].length

        return (0 until colCount).map { colIndex ->
            matrix.map { row -> row[colIndex] }
        }.map { it.joinToString("").trim() }

    }

    private fun solve(solveList: List<Equation>): Long = solveList.sumOf {
        when (it.operator) {
            OPERATIION.ADD -> it.numbers.sum()
            OPERATIION.MULTIPLY -> it.numbers.reduce { a, b -> a * b }
        }
    }

    fun solvePart1(): Long {
        return solve(equations)
    }


    fun solvePart2(): Long {
        return solve(equations2)
    }

}

fun main(args: Array<String>) {
    println("Day 6: ${Day6().solvePart1()}")
    println("Day 6 part 2: ${Day6().solvePart2()}")
}