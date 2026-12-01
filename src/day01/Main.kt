package day01

import java.io.File
import java.io.InputStream

fun main() {
    println("The solution for part 1 is: ${part1()}")
    println("The solution for part 2 is: ${part2()}")
}

private fun part1(): Int {
    val inputStream: InputStream = File("src/day01/input.txt").inputStream()
    val inputLines = mutableListOf<String>()

    inputStream.bufferedReader().forEachLine { inputLines.add(it) }
    val quantitiesByValue = inputLines.groupingBy { it.toInt() }.eachCount()
    val sorted = quantitiesByValue.toList().sortedByDescending { (_, count) -> count }
    val result = sorted[0].first * sorted[1].first * sorted[2].first
    return result
}

private fun part2(): Int {
    val inputStream: InputStream = File("src/day01/input.txt").inputStream()
    val inputLines = mutableListOf<String>()

    inputStream.bufferedReader().forEachLine { inputLines.add(it) }
    val quantitiesByValue = inputLines.groupingBy { it.toInt() }.eachCount()
    val sorted = quantitiesByValue.toList().sortedBy { (_, count) -> count }
    val result = sorted[0].first * sorted[1].first * sorted[2].first
    return result
}
