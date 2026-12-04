#!/usr/bin/env kotlin

import java.io.File
import java.io.InputStream

println("day 1")

val inputStream: InputStream = File("input.txt").inputStream()
val numberCount = mutableMapOf<Int, Int>()

inputStream.bufferedReader().forEachLine {
    if (numberCount.containsKey(it.toInt())) {
        numberCount[it.toInt()] = numberCount[it.toInt()]!!.plus(1)
    } else {
        numberCount[it.toInt()] = 1
    }
}

val sortedCount = numberCount.toList().sortedByDescending { (_, value) -> value }
val productThreeMostCommonIDs = sortedCount[0].component1() * sortedCount[1].component1() * sortedCount[2].component1()
println("Product of three most common IDs: $productThreeMostCommonIDs")

val leastCommonIDs = sortedCount.takeLast(3)
val productThreeLeastCommonIDs = leastCommonIDs[0].component1() * leastCommonIDs[1].component1() * leastCommonIDs[2].component1()
println("Product of three least common IDs: $productThreeLeastCommonIDs")