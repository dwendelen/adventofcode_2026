package day02

import utils.asResource

fun main() {
//    val file = "day02/example2.txt"
    val file = "day02/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()
    
    // Because every letter is a jump of 6
    // Except between letters, even when letters are missing
    val result = lines[0].length * 6 - 5

    println(result)
}

