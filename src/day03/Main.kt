package day03

import java.io.File
import java.io.InputStream

fun main() {
    println("The solution for part 1 is: ${part1()}")
    println("The solution for part 2 is: ${part2()}")
}

private fun part1(): Int {
    val inputStream: InputStream = File("src/day03/inputTest.txt").inputStream()
    val inputLines = mutableListOf<String>()
    var numberOfSquares = 0
    inputStream.bufferedReader().forEachLine { inputLines.add(it) }
    for (y in inputLines.indices) {
        for (x in inputLines[y].indices) {
            if (inputLines[y][x] == '#') {
                numberOfSquares += countSquares(x, y, inputLines)
            }
        }
    }
    return numberOfSquares
}

private fun countSquares(topLeftX: Int, topLeftY: Int, grid: List<String>): Int {
    var count = 0
    val smallerEdge = minOf(grid.size - 1 - topLeftY, grid[0].length - 1 - topLeftX)
    for (size in 1..smallerEdge) {
        if (grid[topLeftY][topLeftX + size] == '#' &&
            grid[topLeftY + size][topLeftX] == '#' &&
            grid[topLeftY + size][topLeftX + size] == '#'
        ) {
            count++
        }
    }
    return count
}

private fun part2(): Int {
    val inputStream: InputStream = File("src/day03/inputTest.txt").inputStream()
    val inputLines = mutableListOf<String>()
    var numberOfSquares = 0
    inputStream.bufferedReader().forEachLine { inputLines.add(it) }

    val cornerCandidates: MutableList<Pair<Int, Int>> = mutableListOf()
    for (y in inputLines.indices) {
        for (x in inputLines[y].indices) {
            if (inputLines[x][y] == '#')
                cornerCandidates.add(Pair(x, y))
        }
    }

    for (cornerA in cornerCandidates) {
        for (cornerB in cornerCandidates) {
            if (cornerA == cornerB) continue
            val dx = cornerB.first - cornerA.first
            val dy = cornerB.second - cornerA.second

            val cornerC = Pair(cornerB.first - dy, cornerB.second + dx)
            val cornerD = Pair(cornerA.first - dy, cornerA.second + dx)

            if ((cornerC in cornerCandidates) && cornerD in cornerCandidates) {
                numberOfSquares++
            }

        }
    }
    return numberOfSquares / 4
}