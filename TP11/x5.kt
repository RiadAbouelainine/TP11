package TP11
fun divide(dividende: Int, diviseur: Int): Double? {
    return try {
        dividende.toDouble() / diviseur
    } catch (e: ArithmeticException) {
        println("Erreur : division par zéro impossible !")
        null
    }
}

fun main() {
    val a = 10
    val b = 2
    val resultat1 = divide(a, b)
    println("Résultat de $a / $b = $resultat1")
}
