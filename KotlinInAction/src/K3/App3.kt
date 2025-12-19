package K3

fun main() {
    val points = setOf(Point(0,0), Point(2,3), Point(-1,5))
    val v1 = joinPoints(points)
    val v2 = joinPoints(prefix = "[", suffix = "]", points = points)
    val mDistance = points.first().manhattanDistanceTo(points.last())
    println(v1)
    println(v2)
    println("The Manhattan distance from the first to the last: $mDistance")
    println("The first point is at the origin: %b".format(points.first().isOrigin))
}