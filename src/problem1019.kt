fun main() {
    var n = readLine()!!.toInt()
    val hour = n/3600
    n %= 3600
    val minute = n/60
    n %= 60


    println("$hour:$minute:$n")
}