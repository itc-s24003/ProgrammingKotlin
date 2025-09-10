package exam01

import kotlin.random.Random

fun main() {
    val price = Random.nextInt(100, 9001)
    println("購入金額: ${price}円")

    print("支払う金額を入力してください: ")
    val payment = readln().toInt()

    if (payment < price) {
        println("足りません")
        return
    }

    var change = payment - price
    println("お釣り: ${change}円")

    val denominations = listOf(10000, 5000, 2000, 1000, 500, 100, 50, 10, 5, 1)

    for (denomination in denominations) {
        val count = change / denomination
        if (count > 0) {
            println("${denomination}円: ${count}枚")
            change %= denomination
        }
    }
}
