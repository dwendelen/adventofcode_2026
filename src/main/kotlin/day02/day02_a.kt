package day02

import utils.asResource

fun main() {
//    val file = "day02/example1.txt"
    val file = "day02/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()
    
    val program = lines[0]
        .map { 
            when(it) {
                'r' -> 0
                'o' -> 1
                'y' -> 2
                'g' -> 3
                'b' -> 4
                'v' -> 5
                else -> throw IllegalArgumentException()
            }
        }
    
    var pos = 0
    program.forEach { tgt ->
        val subPos = pos % 6
        var steps = tgt - subPos
        if(steps <= 0) {
            steps += 6
        }
        pos += steps
    }

    println(pos)
}

