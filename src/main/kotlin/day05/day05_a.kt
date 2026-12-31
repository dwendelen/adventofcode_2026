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
    fun find(state: Int, cnt: Int) {
        if(cnt == 0) {
            acc.add(state)
            return
        }
        instructions.forEach { instr ->
            val newState = instr(state)
            find(newState, cnt - 1)
        }
    }
    find(0, 0)
    find(0, 1)
    find(0, 2)
    find(0, 3)
    
    val result = acc.sum()
    
    println(result)
}
