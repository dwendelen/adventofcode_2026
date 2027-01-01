package day07

import utils.asResource

fun main() {
//    val file = "day07/example.txt"
    val file = "day07/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val register = lines.map { line ->
        val pieces = line.split(" ")
        val fn: InstructionA =
            if (pieces[2] == "at") {
                val xy = pieces[3].split(",")
                    .map { it.toInt() }
                val x = xy[0]
                val y = xy[1]
                object : InstructionA {
                    override fun calc(register: RegisterA): Pair<Int, Int> {
                        return x to y
                    }
                }
            } else if (pieces[3] == "from") {
                val ref = pieces[4]
                val dxy = pieces[2].split(",")
                    .map { it.toInt() }
                val dx = dxy[0]
                val dy = dxy[1]
                object : InstructionA {
                    override fun calc(register: RegisterA): Pair<Int, Int> {
                        val [x, y] = register[ref]!!.calc(register)
                        return x + dx to y + dy
                    }
                }
            } else if (pieces[2] == "between") {
                val ref1 = pieces[3]
                val ref2 = pieces[5]
                object : InstructionA {
                    override fun calc(register: RegisterA): Pair<Int, Int> {
                        val [x1, y1] = register[ref1]!!.calc(register)
                        val [x2, y2] = register[ref2]!!.calc(register)
                        return (x1 + x2) / 2 to (y1 + y2) / 2
                    }
                }
            } else {
                throw IllegalArgumentException()
            }
        pieces[0] to fn
    }
        .associate { it }

    val shovel = register["SHOVEL"]!!.calc(register)

    println(shovel)
}

typealias RegisterA = Map<String, InstructionA>
interface InstructionA {
    fun calc(register: RegisterA): Pair<Int, Int>
}
