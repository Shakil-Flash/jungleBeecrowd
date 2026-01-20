import kotlin.math.pow


fun main() {
    val values = readLine()!!.split(" ")

    val A = values[0].toDouble()
    val B = values[1].toDouble()
    val C = values[2].toDouble()

    val pi: Double = 3.14159

    println("TRIANGULO: %.3f".format((A*C)/2))
    println("CIRCULO: %.3f".format(pi * C.pow(2)))
    println("TRAPEZIO: %.3f".format((A + B)* C/2))
    println("QUADRADO: %.3f".format(B.pow(2)))
    println("RETANGULO: %.3f".format(A * B))
}