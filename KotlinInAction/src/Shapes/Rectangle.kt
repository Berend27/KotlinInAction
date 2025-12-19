package Shapes

class Rectangle(var width: Double, var height: Double, var label: String) {
    val area get() = height * width

    fun scale(factor: Double) {
        width *= factor
        height *= factor
    }
}