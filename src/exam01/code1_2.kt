package exam01

/**
 * 映画館の料金を計算するプログラム
 * シニア→一般→子供 の順で人数を入力して
 * 一人あたりの料金は シニア: 1,300円  一般: 2,000円  子供: 1,000円
 * ただし、10名以上の場合は、各200円割引
 */
fun main() {

    print("シニアの人数を入力してください: ")
    val sinia = readln().toInt()

    print("一般の人数を入力してください: ")
    val adults = readln().toInt()

    print("子供の人数を入力してください: ")
    val children = readln().toInt()

    val siniaPrice = 1300
    val adultPrice = 2000
    val childPrice = 1000

    val totalPeople = sinia + adults + children

    val discount = if (totalPeople >= 10) 200 else 0

    val finalsiniaPrice = siniaPrice - discount
    val finalAdultPrice = adultPrice - discount
    val finalChildPrice = childPrice - discount

    val totalPrice = sinia * finalsiniaPrice +
            adults * finalAdultPrice +
            children * finalChildPrice

    println("合計金額: ${totalPrice}円")
}
