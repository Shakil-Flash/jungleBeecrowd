fun main() {
    val spentFuel = 12
    val tripHour = readLine()!!.toInt()
    val averageSpeed = readLine()!!.toInt()

    val neededFuel: Double = (tripHour.toDouble() * averageSpeed)/spentFuel

    println("%.3f".format(neededFuel))
}