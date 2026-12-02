package day02

import java.io.File
import java.io.InputStream

fun main() {
    println("The solution for part 1 is: ${part1()}")
    println("The solution for part 2 is: ${part2()}")
}

private fun part1(): Int {
    val input = File("src/day02/input.txt").readText().trim()

    val waypoints = "roygbv"
    var currentCharIndex = 0
    var totalDistance = 0

    for (char in input) {
        val goalIndex: Int = waypoints.indexOf(char)
        var distance = (goalIndex - currentCharIndex +6) % 6
        if (distance == 0) distance = 6

        totalDistance += distance
        currentCharIndex = goalIndex
    }
    return totalDistance
}

private fun part2(): Int {
    val input = File("src/day02/input.txt").readText().trim()

    val waypoints = "roygbv"
    val counts = mutableListOf<Int>(0,0,0,0,0,0)

    for (char in input) {
        val i = waypoints.indexOf(char)
        if (i != -1) counts[i]++
    }

    var currentCharIndex = 0
    var totalDistance = 0
    repeat(counts.sum()) {
        for (distance in 6 downTo 1) {
            val goalIdx = (currentCharIndex + distance) % 6
            if (counts[goalIdx] > 0) {
                counts[goalIdx]--
                totalDistance += distance
                currentCharIndex = goalIdx
                break
            }
        }
    }
    return totalDistance
}