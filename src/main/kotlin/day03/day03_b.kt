package day03

import utils.asResource

fun main() {
//    val file = "day03/example2.txt"
    val file = "day03/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val positions = lines
        .flatMapIndexed { r, row -> 
            row.flatMapIndexed { c, ch ->
                if(ch == '#') {
                    listOf(r to c)
                } else {
                    emptyList()
                }
            }
        }

    val subResult = cross(positions, positions)
        .filter { [a, b] ->
            a != b
//            a.first < b.first || a.first == b.first && a.second < b.second
        }
        .filter { [a, b] ->
            val dy = b.first - a.first
            val dx = b.second - a.second
            
            b.first + dx to b.second - dy in positions &&
            a.first + dx to a.second - dy in positions
        }
        .count()

    val result = subResult / 4
    
    println(result)
}

private fun <A> cross(a: List<A>, b: List<A>): List<Pair<A, A>> {
    return a.flatMap { aa ->
        b.map { bb ->
            aa to bb
        }
    }
}