package day08

import utils.asResource
import kotlin.math.sqrt

fun main() {
//    val seed = "abcde"
//    val start = 60L + 100000000000000 - 1L // 0-indexed
//    val length = 8
    val seed = "vnjqwtdb"
    val start = 1683L + 100000000000000L - 1L // 0-indexed
    val length = 16


    (start until start + length).forEach {
        val result = find(seed, it)
        print(result)
    }
    println()
}

fun find(seed: String, num: Long): Char {
    if(num < seed.length) {
        return seed[num.toInt()]
    }
    val reduced = num - seed.length
    val estimatedN = estimateN(reduced)
    val n = refineN(reduced, estimatedN)
    val max = len(n)
    val distFromEnd = max - reduced - 1
    val startText = n + distFromEnd - 1
    return find(seed, startText)
}

private fun estimateN(num: Long): Long {
    // [Seed] [1] [2 ] [3  ] [4   ] [5    ]
    // len = seed.len + (n + 1) * n / 2
    // 0 = n^2 + n - 2 * (len - seed.len)
    // D = b^2 - 4ac
    // D = 1 - 4 * 1 * - 2 * (len - seed.len)
    // D = 1 + 8 (len - seed.len)
    // n = (b + sqrt(D)) / 2
    // n = (sqrt(D) + 1) / 2
    
    val d = 1 + 8 * num
    val double = (sqrt(d.toDouble()) + 1.0) / 2.0
    val ceil = Math.ceil(double).toLong()
    return ceil
}

private fun refineN(num: Long, n: Long): Long {
    val floor = len(n - 1)
    val ceil = len(n)
    if(num < floor) {
        return refineN(num, n - 1)
    }
    if(num >= ceil) {
        return refineN(num, n + 1)
    }
    return n
}

private fun len(n: Long): Long {
    return (n + 1) * n / 2
}