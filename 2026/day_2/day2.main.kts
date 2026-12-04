#!/usr/bin/env kotlin

import java.io.File

println("day 2")

val instructions = File("input.txt").readText(Charsets.UTF_8).trim()

println("Total distance: ${totalDistance(instructions)}")

val optimizedInstructions = optimize(instructions)
println("Total optimized distance: ${totalDistance(optimizedInstructions)}")

fun totalDistance(instructions: String): Int {
    var position = 'r'
    var totalDistance = 0

    for (i in instructions) {
        totalDistance += distance(position, i)
        position = i
    }

    return totalDistance
}

fun distance(a: Char, b: Char): Int {
    val waypointPattern = mapOf('r' to 1, 'o' to 2, 'y' to 3, 'g' to 4, 'b' to 5, 'v' to 6)

    val indexA = waypointPattern[a]!!
    val indexB = waypointPattern[b]!!

    if (indexA < indexB) {
        return indexB - indexA
    }

    if (indexA > indexB) {
        return indexB + 6 - indexA
    }

    return 6
}

fun optimize(input: String): String {
    // 'r's first, then 'v', b g y o ..
    val charCount = mutableMapOf<Char, Int>('r' to 0, 'o' to 0, 'y' to 0, 'g' to 0, 'b' to 0, 'v' to 0)
    for (i in input) {
        charCount[i] = charCount[i]!! + 1
    }
    val optimizedString = "r".repeat(charCount['r']!!)+"v".repeat(charCount['v']!!)+"b".repeat(charCount['b']!!)+"g".repeat(charCount['g']!!)+"y".repeat(charCount['y']!!)+"o".repeat(charCount['o']!!)

    return optimizedString
}

// Idiomatic Kotlin
//#!/usr/bin/env kotlin
//
//import java.io.File
//
//val WAYPOINTS = "roygbv"
//val OPTIMAL_ORDER = "rvbgyo"
//
//fun distance(from: Char, to: Char): Int {
//    val a = WAYPOINTS.indexOf(from).also { require(it >= 0) { "Onbekend waypoint: $from" } }
//    val b = WAYPOINTS.indexOf(to).also { require(it >= 0) { "Onbekend waypoint: $to" } }
//    // Vooruit rond de cirkel; hetzelfde waypoint = een volledig rondje (6)
//    return (b - a - 1).mod(WAYPOINTS.length) + 1
//}
//
//fun totalDistance(instructions: String): Int =
//    ("r" + instructions).zipWithNext(::distance).sum()
//
//fun optimize(input: String): String {
//    val counts = input.groupingBy { it }.eachCount()
//    return OPTIMAL_ORDER.map { c -> c.toString().repeat(counts[c] ?: 0) }.joinToString("")
//}
//
//println("day 2")
//
//val instructions = File("input.txt").readText().trim()
//
//println("Total distance: ${totalDistance(instructions)}")
//println("Total optimized distance: ${totalDistance(optimize(instructions))}")