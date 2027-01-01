package day06

import utils.asResource
import kotlin.math.abs

fun main() {
    // The one in the middle is the one furthest away from the corners
//    val file = "day06/example.txt"
//    val tgt = 7
//    val coordinate1 = 11 to 20
//    val coordinate2 = 10 to 22
//    val coordinate3 = 12 to 20
    val file = "day06/input.txt"
    val coordinate1 = 47 to 30
    val coordinate2 = 29 to 59
    val coordinate3 = 56 to 35
    val tgt = 2026

    val lines = file.asResource()
        .readText()
        .lines()

    val neighbours = lines
        .flatMap { line ->
            val pieces = line.split("-")
            val num1 = pieces[0].toInt()
            val nums = pieces[1].split(",").map { it.toInt() }
            nums.flatMap { num ->
                listOf(num to num1, num1 to num)
            }
        }
        .groupBy({ it.first }, { it.second })

    fun distBetween(from: Int, to: Int): Int {
        val dist = mutableMapOf(from to 0)
        var todo = listOf(from)

        while (todo.isNotEmpty()) {
            val head = todo.first()
            todo = todo.drop(1)
            neighbours[head]!!.forEach { n ->
                val newDist = dist[head]!! + 1
                val oldDist = dist[n]
                if (oldDist == null || newDist < oldDist) {
                    dist[n] = newDist
                    todo += n
                }
            }
        }

        return dist[to]!!
    }

    val dist1 = distBetween(tgt, 1)
    val dist2 = distBetween(tgt, 2)
    val dist3 = distBetween(tgt, 3)

    // There are ways to do this mathematical, but I am too lazy for that

    for (x in coordinate1.first - dist1..coordinate1.first + dist1) {
        for (y in coordinate1.second - dist1..coordinate1.second + dist1) {
            val d1 = abs(x - coordinate1.first) + abs(y - coordinate1.second)
            val d2 = abs(x - coordinate2.first) + abs(y - coordinate2.second)
            val d3 = abs(x - coordinate3.first) + abs(y - coordinate3.second)
//            println("$d1 - $dist1, $d2 - $dist2, $d3 - $dist3)")
            if (
                d1 == dist1 &&
                d2 == dist2 &&
                d3 == dist3
            ) {
                println("Found: $x,$y")
            }
        }
    }
    println("Done")
}
