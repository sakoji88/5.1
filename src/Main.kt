fun readPoint(name: String): Point {
    while (true) {
        try {
            print("Точка $name (x y): ")
            val (x, y) = readLine()!!.split(" ").map { it.toDouble() }
            return Point(x, y)
        } catch (e: Exception) {
            println("Ошибка! Введите два числа через пробел")
        }
    }
}

fun main() {
    val triangle = Triangle(readPoint("A"), readPoint("B"), readPoint("C"))
    val p = readPoint("P")

    println(if (triangle.contains(p)) "Точка ВНУТРИ" else "Точка СНАРУЖИ")
}