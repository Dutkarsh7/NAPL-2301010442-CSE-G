data class Student(val name: String, val percentage: Double)

fun main() {

    val students = listOf(
        Student("Asha", 82.5),
        Student("Ravi", 35.0),
        Student("Meena", 67.0),
        Student("John", 48.5)
    )

    // (a) Names of students who passed
    println("Passed Students:")

    for (s in students) {
        if (s.percentage >= 40) {
            println(s.name)
        }
    }

    // (b) Names sorted by percentage in descending order
    val sorted = students.sortedByDescending { it.percentage }

    println("Students in Descending Order:")

    for (s in sorted) {
        println(s.name)
    }

    // (c) Average percentage
    var total = 0.0

    for (s in students) {
        total = total + s.percentage
    }

    val average = total / students.size

    println("Average Percentage: $average")

    // (d) Pass and Fail count
    var pass = 0
    var fail = 0

    for (s in students) {
        if (s.percentage >= 40) {
            pass++
        } else {
            fail++
        }
    }

    println("Pass Count: $pass")
    println("Fail Count: $fail")
}
