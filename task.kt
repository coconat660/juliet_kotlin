fun main() {
    // Variables
    val studentName = "John Doe"
    val numberOfSubjects = 5
    val marks = arrayOf(75, 62, 48, 85, 55)

    var total = 0
    var passCount = 0
    var failCount = 0

    // FOR loop: calculate total, pass, fail
    for (mark in marks) {
        total += mark

        if (mark >= 50) {
            passCount++
        } else {
            failCount++
        }
    }

    // Calculate average
    val average = total / numberOfSubjects.toDouble()

    println("Student Name: $studentName")
    println("Total Score: $total")
    println("Average: $average")
    println("Pass subjects: $passCount")
    println("Fail subjects: $failCount")

    // WHILE loop: print distinction marks (>70)
    println("Distinction marks (above 70):")
    var i = 0
    while (i < marks.size) {
        if (marks[i] > 70) {
            println(marks[i])
        }
        i++
    }

    // Conditional statement for grade
    val grade = if (average >= 70) {
        "A"
    } else if (average >= 60) {
        "B"
    } else if (average >= 50) {
        "C"
    } else {
        "Fail"
    }

    println("Grade: $grade")
}