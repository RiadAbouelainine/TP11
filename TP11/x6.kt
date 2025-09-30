package TP11
class NegativeNumberException(message: String) : Exception(message)
fun convertToInt(str: String): Int? {
    return try {
        val number = str.toInt() // conversion en Int
        if (number < 0) {
            throw NegativeNumberException("Erreur")
        }
        number
    } catch (e: NumberFormatException) {
        println("Erreur : '$str'")
        null
    } catch (e: NegativeNumberException) {
        println(e.message)
        null
    }
}

fun main() {
    val inputs = listOf("42", "-5", "abc", "100")

    for (input in inputs) {
        val result = convertToInt(input)
        println("Conversion de '$input' = $result")
        println("-")
    }
}
