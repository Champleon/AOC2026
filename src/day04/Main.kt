package day04

import java.io.File

fun main() {
    val input: List<String> = File("src/day04/input.txt").readLines()
    println("The solution for part 1 is: ${part1(input)}")
    println("The solution for part 2 is: ${part2(input)}")
}

private fun part1(input: List<String>): Int
{
    var numberOfInstructions = 0
    for (line in input) {
        val barcode = line.trim()
        var shortestInstructionLength = barcode.length
        for (shortestLength in 1 .. barcode.length) {
            if (isValid(barcode, shortestLength)) {
                shortestInstructionLength = shortestLength
                break
            }
        }
        numberOfInstructions += shortestInstructionLength
    }
    return numberOfInstructions
}

private fun isValid(code: String, length: Int): Boolean {
    for (i in 0 .. length - 1) {
        var color = '?'
        var j = i
        while (j < code.length) {
            val cur = code[j]
            if (cur != '?') {
                if (color == '?') {
                    color = cur
                } else if (color != cur) {
                    return false
                }
            }
            j += length
        }
    }
    return true
}

private fun part2(input:List<String>): Int {
    val barcode = input.joinToString("")
    var shortestInstructionLength = barcode.length
    for (shortestLength in 1 .. barcode.length) {
        if (isValid(barcode, shortestLength)) {
            shortestInstructionLength = shortestLength
            break
        }
    }
    return shortestInstructionLength
}