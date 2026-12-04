package day01

import util.readLines
import kotlin.time.measureTime

fun computeResult(input: List<String>, mostCommon: Boolean): Long {
    return input.fold(mutableMapOf<String, Long>()) { acc, next ->
        acc[next] = acc.getOrDefault(next, 0) + 1
        acc
    }
        .toList()
        .sortedBy { (_, value) -> value * if (mostCommon) -1 else 1 }
        .take(3)
        .fold(1L) { acc, next -> acc * next.first.toLong() }
}

fun main() {
    fun part1(input: List<String>): Long {
        return computeResult(input, true)
    }

    fun part2(input: List<String>): Long {
        return computeResult(input, false)
    }

    val testInput = readLines("Day01_test")
    check(part1(testInput).also { println("1. Test Result: $it") } == 186276L)
    check(part2(testInput).also { println("2. Test Result: $it") } == 193050L)

    val input = readLines("Day01")

    measureTime {
        println(part1(input))
    }.also { println("Solved part 1 in $it") }

    measureTime {
        println(part2(input))
    }.also { println("Solved part 2 in $it") }
}
