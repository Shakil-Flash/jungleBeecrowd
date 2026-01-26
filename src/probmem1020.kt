fun main() {
    var n = readLine()!!.toInt()

    val year = n/365
    n %= 365
    val month = n/30
    n %= 30

  println("$year ano(s)")
    println("$month mes(es)")
    println("$n dia(s)")
}