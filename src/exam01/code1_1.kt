package exam01

/**
 * キーボードから数字を入力して、1から入力された数までの
 * FizzBuzz を出力します。(数字以外は入力されない前提でOKです)
 *
 * FizzBuzz とは、
 * 3の倍数のときに Fizz
 * 5の倍数のときに Buzz
 * 3と5の倍数のときに FizzBuzz
 * それ以外のときは 数字をそのまま出力する
 * よくあるプログラムの練習問題です。
 */
fun main() {
    print("数字を入力してください: ")
    val end = readln().toInt()
    (1..end).forEach {
        val result = if (it % 15 == 0) {
            "FizzBuzz"
        } else if (it % 5 == 0) {
            "Buzz"
        } else if (it % 3 == 0) {
            "Fizz"
        } else {
            it.toString()
        }
        println(result)
    }
}
