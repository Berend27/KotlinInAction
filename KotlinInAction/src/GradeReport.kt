fun main() {
    val grades = mutableListOf(100, 76, -3, 58, 100)
    displayAverage(grades)
    println("Changing the -3 to a 93 ...")
    grades[grades.indexOf(-3)] = 93
    displayAverage(grades)
    printFailingGrades(grades, 50)
    val studentGrades = mutableMapOf(
        "Alice" to 100,
        "Sam" to 76,
        "Carly" to 93,
        "Bob" to 58,
        "Freddy" to 100
    )
    studentsToGrades(studentGrades)
}

fun averageGrade(grades: List<Int>): Double {
    if (grades.isEmpty()) throw IllegalArgumentException("No grades have been entered.")
    var durchschnitt = 0.0
    for (grade in grades) {
        if (grade in 0..105)
            durchschnitt += grade
        else throw IllegalArgumentException("Invalid Grade: $grade. Grades can be from 0 to 105.")
    }
    return durchschnitt / grades.size
}

fun displayAverage(grades: List<Int>) {
    try {
        val durchschnitt = averageGrade(grades)
        println("The average grade was $durchschnitt.")
    } catch (iae: IllegalArgumentException) {
        println("Error processing grades: ${iae.message}")
    }
}

fun printFailingGrades(grades: List<Int>, threshold: Int) {
    val failingGrades = grades.filter { it < threshold }
    if (failingGrades.isNotEmpty()) {
        print("The failing grades are ")
        var counter = 0
        while (counter < failingGrades.size) {
            print("${failingGrades[counter]} ")
            counter++
        }
        println()
    } else println("No one failed!")
}

fun studentsToGrades(studentGrades: Map<String, Int>) {
    for ((name, grade) in studentGrades) {
        println("$name -> $grade")
    }
}