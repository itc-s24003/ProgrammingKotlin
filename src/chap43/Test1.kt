package chap43

fun main() {
    testPublic()
    testPublic2()

    val a = TestPublic()
    val b: TestAbstract = a.testClass
    println(b)
}