fun main() {
    var n = readLine()!!.toDouble()

    val hundred = n / 100
    n %= 100
    val fifty = n / 50
    n %= 50
    val twenty = n / 20
    n %= 20
    val ten = n / 10
    n %= 10
    val five = n / 5
    n %= 5
    val two = n / 2
    n %= 2
    val one = n / 1
    n %= 1
    val n1 = n / 0.50
    n %= 0.50
    val n2 = n / 0.25
    n %= 0.25
    val n3 = n / 0.10
    n %= 0.10
    val n4 = n / 0.05
    n %= 0.5
    val n5 = n / 0.01

    println("NOTAS:")
    println("${hundred.toInt()} nota(s) de R$ 100.00")
    println("${fifty.toInt()} nota(s) de R$ 50.00")
    println("${twenty.toInt()} nota(s) de R$ 20.00")
    println("${ten.toInt()} nota(s) de R$ 10.00")
    println("${five.toInt()} nota(s) de R$ 5.00")
    println("${two.toInt()} nota(s) de R$ 2.00")
    println("MOEDAS:")
    println("${one.toInt()} moeda(s) de R$ 1.00")
    println("${n1.toInt()} moeda(s) de R$ 0.50")
    println("${n2.toInt()} moeda(s) de R$ 0.25")
    println("${n3.toInt()} moeda(s) de R$ 0.10")
    println("${n4.toInt()} moeda(s) de R$ 0.05")
    println("${n5.toInt()} moeda(s) de R$ 0.01")


}