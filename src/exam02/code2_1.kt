package exam02

import kotlin.random.Random

fun main() {
    val dice6 = Dice(name = "通常の6面サイコロ")
    val dice20 = Dice(name = "20面ダイス", maxNumber = 20)

    println("${dice6.name} を振ります → 出目: ${dice6.roll()}")
    println("${dice20.name} を振ります → 出目: ${dice20.roll()}")
}

class Dice(
    val name: String,              // 識別用の名前
    val maxNumber: Int = 6         // 最大目（デフォルトは6面）
) {
    var number: Int = 1            // 現在の出目（初期値は1）
        private set                // 外からは変更不可（rollでのみ変更）

    // サイコロを振る
    fun roll(): Int {
        number = Random.nextInt(1, maxNumber + 1)
        return number
    }
}

