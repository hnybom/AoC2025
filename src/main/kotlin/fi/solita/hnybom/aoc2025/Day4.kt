package fi.solita.hnybom.fi.solita.hnybom.aoc2025

import fi.solita.hnybom.aoc2025.common.Common
import fi.solita.hnybom.aoc2025.common.Coordinate
import kotlin.math.abs
import kotlin.math.floor

class Day4 {

    data class PaperRollMapTile(val coordinate: Coordinate, val isPaper: Boolean)

    private val input = Common.readInput(4, false).readLines()

    private val paperRollMap = input.flatMapIndexed { y, string ->
        string.mapIndexed { x, char ->
            val coord = Coordinate(x.toLong(), y.toLong())
            coord to PaperRollMapTile(coord, char == '@')
        }
    }.toMap()

    fun getAdjacentPapers(paper: PaperRollMapTile, currentMap: Map<Coordinate, PaperRollMapTile>): List<PaperRollMapTile> {
        return Common.getAdjacentCoordinates(paper.coordinate).mapNotNull { coordinate ->
            currentMap[coordinate]
        }
    }

    fun iteratePaperMovements(currentMap: Map<Coordinate, PaperRollMapTile>, acc: Long): Long {
        val movablePapers = currentMap.values.filter { it.isPaper }.mapNotNull { tile ->
            val isMovable = getAdjacentPapers(tile, currentMap).filter { it.isPaper }.size < 4
            if (isMovable) tile else null
        }

        if (movablePapers.isEmpty()) return acc

        val newMap = currentMap.map {
            if(movablePapers.contains(it.value)) it.key to PaperRollMapTile(it.key, false)
            else it.key to it.value
        }.toMap()
        return iteratePaperMovements(newMap, acc + movablePapers.size)

    }

    fun solvePart1(): Long {
        return paperRollMap.values.filter { it.isPaper }.count { tile ->
            getAdjacentPapers(tile, paperRollMap).filter { it.isPaper }.size < 4
        }.toLong()
    }

    fun solvePart2(): Long {
        return iteratePaperMovements(paperRollMap, 0)
    }

}

fun main(args: Array<String>) {
    println("Day 4: ${Day4().solvePart1()}")
    println("Day 4 part 2: ${Day4().solvePart2()}")
}