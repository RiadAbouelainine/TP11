package TP11
fun main() {
    val Pair = fun(n: Int): Boolean {
        return n % 2 == 0
    }
    val nombres=listOf<Int>(11,22,33,44,55)
    for (n in nombres) {
        if (Pair(n)) {
            println("$n est pair")
        } else {
            println("$n est impair")
        }
    }
}
