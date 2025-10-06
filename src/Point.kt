import kotlin.math.*

class Point(val x: Double, val y: Double) {
    fun distance(other: Point) = sqrt((x - other.x).pow(2) + (y - other.y).pow(2))
}

class Triangle(val a: Point, val b: Point, val c: Point) {
    fun area(p1: Point, p2: Point, p3: Point): Double {
        val ab = p1.distance(p2)
        val bc = p2.distance(p3)
        val ca = p3.distance(p1)
        val p = (ab + bc + ca) / 2.0
        return sqrt(p * (p - ab) * (p - bc) * (p - ca))
    }

    fun contains(p: Point) = abs(
        area(p, a, b) + area(p, b, c) + area(p, c, a) - area(a, b, c)
    ) < 1e-9
}