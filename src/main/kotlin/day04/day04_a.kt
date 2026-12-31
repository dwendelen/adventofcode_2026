package day04

import utils.asResource

fun main() {
//    val file = "day04/example.txt"
    val file = "day04/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()
    
    val result = lines.sumOf { required ->
        (1 .. required.length).first { len ->
            println(required + " " + len)
            
            (0 until len).all { offset ->
                val places = (offset until required.length step len)
                val charIdx = places.firstOrNull { required[it] != '?' }
                if (charIdx == null) {
                    true
                } else {
                    val char = required[charIdx]
                    places.all { required[it] == '?' || required[it] == char }
                }
            }
        }
    }
    
    println(result)
}
