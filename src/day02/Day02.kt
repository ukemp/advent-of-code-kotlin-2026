package day02

import util.readLines
import kotlin.time.measureTime

fun main() {

    val waypoints = "roygbv"

    val length = waypoints.length

    fun nextDistance(current: Int, color: Char): Int {
        val i = waypoints.indexOf(color)
        return if (i > current) {
            i - current
        } else {
            i + length - current
        }
    }

    fun distanceOf(program: String): Int {
        return program.fold(0) { position, color ->
            val relativePosition = position % length
            position + nextDistance(relativePosition, color)
        }
    }

    fun part1(program: String): Long {
        return distanceOf(program).toLong()
    }

    fun part2(program: String): Long {
        val rearranged = program.toMutableList()
        var position = 0

        for (i in 0..<rearranged.lastIndex) {
            val current = rearranged[i]
            val relativePosition = position % length
            val remaining = rearranged.subList(i, rearranged.size) // Include current!
            val distances = waypoints.mapNotNull { waypoint ->
                if (remaining.contains(waypoint)) {
                    waypoint to nextDistance(relativePosition, waypoint)
                } else {
                    null
                }
            }
            if (distances.isNotEmpty()) {
                val max = distances.toList().maxBy { it.second }
                position += max.second
                if (max.first != current) {
                    val j = remaining.indexOf(max.first) + i
                    rearranged[j] = current
                    rearranged[i] = max.first
                }
            } else {
                position += nextDistance(relativePosition, rearranged[i])
            }
        }
        val newProgram = rearranged.joinToString(separator = "")
        return distanceOf(newProgram).toLong()
    }

    check(part1("obbvb").also { println("1. Test Result: $it") } == 16L)

    check(part2("rybryb").also { println("2. Test Result: $it") } == 32L)
    check(part2("vrvbvg").also { println("3. Test Result: $it") } == 33L)
    check(part2("groovyyoyo").also { println("4. Test Result: $it") } == 55L)
    check(part2("roygbvroygbvroygbv").also { println("5. Test Result: $it") } == 103L)

    val input = readLines("Day02")

    measureTime {
        println(part1(input[0]))
    }.also { println("Solved part 1 in $it") }

    measureTime {
        println(part2(input[0]))
    }.also { println("Solved part 2 in $it") }
}
