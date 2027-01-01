package day06

import utils.asResource

fun main() {
    // The one in the middle is the one furthest away from the corners
//    val file = "day06/example.txt"
    val file = "day06/input.txt"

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
    
    val dist = corners
        .associate { it to 0 }
        .toMutableMap()
    
    var todo = corners
    
    while(todo.isNotEmpty()) {
        val head = todo.first()
        todo = todo.drop(1)
        neighbours[head]!!.forEach { n ->
            val newDist = dist[head]!! + 1
            val oldDist = dist[n]
            if(oldDist == null || newDist < oldDist) {
                dist[n] = newDist
                todo += n
            }
        }
    }

    val result = dist
        .maxBy { it.value }
        .key

//    val result = 0

    println(result)
}
