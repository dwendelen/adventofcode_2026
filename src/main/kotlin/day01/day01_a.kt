package day01

import utils.asResource

fun main() {
//    val file = "day01/example.txt"
    val file = "day01/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()
    
    val nums = lines.map { it.toInt() }

    val top3 = nums.groupBy { it }
        .mapValues { it.value.size }
        .entries
        .sortedBy { it.value }
        .map { it.key }
        .reversed()
        .take(3)

    val result = top3.reduce { a, b -> a * b }

    println(result)
}

