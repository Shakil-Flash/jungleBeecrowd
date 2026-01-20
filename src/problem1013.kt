import kotlin.math.abs

fun main() {
    val (A, B, C) = readLine()!!.split(" ").map(String::toInt)

    val maiorAB = (A + B + abs(A - B)) / 2
    val maiorFinal = (maiorAB + C + abs(maiorAB - C)) / 2

    println("$maiorFinal eh o maior")
    println("Hello Friends")
}