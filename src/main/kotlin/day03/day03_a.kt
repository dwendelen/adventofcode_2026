package day03

import utils.asResource

fun main() {
//    val file = "day03/example1.txt"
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

    val result = cross(positions, positions)
        .filter { [a, b] ->
            a.first < b.first && a.second < b.second
        }
        .filter { [a, b] ->
            a.first to b.second in positions &&
                    b.first to a.second in positions &&
                    b.first - a.first == b.second - a.second
        }
        .count()

    // 92 Wrong
    println(result)
}

private fun <A> cross(a: List<A>, b: List<A>): List<Pair<A, A>> {
    return a.flatMap { aa ->
        b.map { bb ->
            aa to bb
        }
    }
}