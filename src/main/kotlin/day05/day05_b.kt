package day05

import utils.asResource

fun main() {
//    val file = "day05/example.txt"
    val file = "day05/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val instructions: List<(Int) -> Int> = lines.first().split(" ")
        .map {
            val instr = it.drop(1).dropLast(1)
            if (instr[0] == '*') {
                val num = instr.drop(1).toInt();
                { i -> (i * num) }
            } else if (instr[0] == '/') {
                val num = instr.drop(1).toInt();
                { i -> (i / num) }
            } else if("->" in instr) {
                val pieces = instr.split("->");
                { i -> i.toString().replace(pieces[0], pieces[1]).toInt() }
            } else if(instr == "oct") {
                { i -> i.toString(8).toInt() }
            } else if(instr == "bksp") {
                { i -> i / 10}
            } else {
                val append = instr.toInt();
                { i -> i * 10 + append }
            }
        }

    val acc = mutableSetOf<Int>()
    fun find(state: Int) {
        if(state in acc) {
            return
        }
        acc.add(state)
        instructions.forEach { instr ->
            val newState = instr(state)
            if(newState <= 9999) {
                find(newState)
            }
        }
    }
    find(0)
    
    val result = acc.map { it.toLong() }.sum()
    
    println(result)
}
