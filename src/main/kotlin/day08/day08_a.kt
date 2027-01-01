package day08

import utils.asResource

fun main() {
//    val seed = "abcde"
//    val start = 60
//    val length = 8
    val seed = "vnjqwtdb"
    val start = 1683
    val length = 16

    var acc = seed
    var i = 1
    while(acc.length < start + length) {
        acc += acc.substring(i - 1, i - 1 + i).reversed()
        i++
    }
    
    val result = acc.subSequence(start - 1, start - 1 + length)
    
    println(result)
}
