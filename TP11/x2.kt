package TP11

import kotlin.random.Random

fun main(){
    val nombres= List(8){ Random.nextInt(1,20) }
    println("la liste aléatoir crée $nombres")

    val pair=nombres.filter { it%2==0 }
    println("les nombres paires sont:$pair")

    val impair=nombres.filter { it%2!=0 }
    println("les nombres impaires sont:$impair")

    val sup=nombres.filter{it>10}
    println("les nombres superieur à 10 sont:$sup")
}