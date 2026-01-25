fun main(args: Array<String>) {

    var n = readLine()!!.toInt()
    println(n)

    val hundred =n/100
    n %= 100
    val fifty = n/50
    n %= 50
    val twenty = n/20
    n %= 20
    val ten = n/10
    n %= 10
    val five = n/5
    n %= 5
    val two = n/2
    n %= 2


    println("$hundred nota(s) de R$ 100,00")
    println("$fifty nota(s) de R$ 50,00")
    println("$twenty nota(s) de R$ 20,00")
    println("$ten nota(s) de R$ 10,00")
    println("$five nota(s) de R$ 5,00")
    println("$two nota(s) de R$ 2,00")
    println("$n nota(s) de R$ 1,00")

}