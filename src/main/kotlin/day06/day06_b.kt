package day06

import utils.asResource
import kotlin.math.max

fun main() {
    // The one in the middle is the one furthest away from the corners
//    val file = "day06/example.txt"
//    val tgt = 7
//    val tgt1 = 11 to 20
//    val tgt2 = 10 to 22
//    val tgt3 = 12 to 20
    val file = "day06/input.txt"
    val tgt1 = 47 to 30
    val tgt2 = 29 to 59
    val tgt3 = 56 to 35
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

    val corners = neighbours
        .filter { it.value.size == 2 }
        .map { it.key }
    
    val corner = corners
        .first()

    val coordinates = mutableMapOf(
        corner to (0 to 0),
        neighbours[corner]!![0] to (0 to 1),
        neighbours[corner]!![1] to (1 to 0),
    )

    // Borders first
    var todo = 
        neighbours[neighbours[corner]!![0]]!! +
        neighbours[neighbours[corner]!![1]]!!
    
    while (todo.isNotEmpty()) {
        val head = todo.first()
        todo = todo.drop(1)
        if(coordinates[head] != null) {
            continue
        }

        val neighs = neighbours[head]!!
        val buddies = neighs
            .map { coordinates[it] }
            .filterNotNull()
        
        if(buddies.size > 2) {
            // Should go diagonally -> must be 2 or 1
            throw IllegalStateException()
        }
        
        if(buddies.size == 1) {
            if(buddies[0] == 0 to 0) {
                throw IllegalStateException()
            }
            if(buddies[0].first == 0) {
                coordinates[head] = 0 to buddies[0].second + 1
            } else if(buddies[0].second == 0) {
                coordinates[head] = buddies[0].first + 1 to 0
            }  else {
                throw IllegalStateException()
            }
        } else {
            coordinates[head] = max(buddies[0].first, buddies[1].first) to max(buddies[0].second, buddies[1].second)
        }
        
        todo += neighbours[head]!!
    }

    val coor1 = coordinates[1]!!
    val coor2 = coordinates[2]!!
    val coor3 = coordinates[3]!!

    // xt = a*x + b*y + c
    // yt = d*x + e*y + f

    (-1 ..1).forEach { a ->
        (-1 ..1).forEach { b ->
            (-1 ..1).forEach { d ->
                (-1 ..1).forEach { e ->
                    val c = tgt1.first - a * coor1.first - b * coor1.second
                    val f = tgt1.second - d * coor1.first - e * coor1.second
                    if (
                        tgt2.first == a * coor2.first + b * coor2.second + c &&
                        tgt2.second == d * coor2.first + e * coor2.second + f &&
                        tgt3.first == a * coor3.first + b * coor3.second + c &&
                        tgt3.second == d * coor3.first + e * coor3.second + f
                    ) {
                        val coor = coordinates[tgt]!!
                        val tgtx = a * coor.first + b * coor.second + c
                        val tgty = d * coor.first + e * coor.second + f
                        println("$tgtx,$tgty")
//                        return
                    }
                }
            }
        }
    }

//    throw IllegalStateException()
}
