import kotlin.math.pow
fun main() {
    val R = readLine()!!.toDouble()
    val pi = 3.14159
    val result: Double = (4/3.0) * pi * R.pow(3)

    println("VOLUME = %.3f".format(result))

}