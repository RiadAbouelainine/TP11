package TP11
fun main(){
    val nombres=listOf<Int>(10,20,30,40,50,60)
    val somme=fun(): Int{
        var total=0
        for(n in nombres){
            total+=n
        }
        return total
    }
    println("La somme des éléments est : ${somme()}")
}
Q