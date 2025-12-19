package K3

import kotlin.math.abs

fun joinPoints(points: Set<Point>, separator: String = " | ",
               prefix: String = "{", suffix: String = "}"): String =
    points.joinToString(separator, prefix, suffix) { "(${it.x},${it.y}"
}

/*
fun joinPoints(points: Set<Point>, separator: String = " | ",
               prefix: String = "{", suffix: String = "}"): String {
    val sb = StringBuilder(prefix)
    val pointsList = points.toList()
    // forEachIndexed could have been used instead of converting to a list
    for (i in 0..(pointsList.size - 1)) {
        sb.append("(${pointsList[i].x},${pointsList[i].y})")
        if (i < pointsList.size - 1)
            sb.append("${separator}")
    }
    sb.append(suffix)
    return sb.toString()
}
 */

class Point(val x: Int, val y: Int)

// Extension
val Point.isOrigin: Boolean
    get() = this.x == 0 && y == 0

fun Point.manhattanDistanceTo(other: Point): Int =
    abs(this.x - other.x) + abs(this.y - other.y)