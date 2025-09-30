package TP11
fun calculate(a: Int,b: Int,operation:(Int, Int)-> Int): Int{
    return operation(a,b)
}
fun main(){
    val somme=calculate(8,8){x,y->x+y}
    val soustraction=calculate(8,8){x,y->x-y}
    val multiplication=calculate(8,8){x,y->x*y}
    println("la somme est $somme")
    println("la soustraction $soustraction")
    println("la multiplication $multiplication")
}
