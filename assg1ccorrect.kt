fun main(){
    val name = "juliet"
    val subject_count = 5
    val marks = arrayOf(70,50,44,76,82)

    //combined loop
    var total_score = 0
    var passed_count = 0
    var failed_count = 0
    for (score in marks){
        total_score +=score 
        if (score >=50){
            passed_count++
        }
        else {
            failed_count++
        }
    }
    //average
    val average = total_score / subject_count

    //grade
     var grade = ""
     if (average >=70 && average <= 100){
        grade ="A"
     }
      else if (average >= 60 && average <= 70){
        grade ="B"
     }
      else if (average >= 50 && average <= 60){
        grade ="C"
     }
     else if (average > 0){
        grade ="Fail"
     }
     else{
        print("")
     }
     println("student: $name")
     println("Total Marks:$total_score")
     println("Average: $average")
     println("Grade: $grade")
     println("Passed Subjects: $passed_count")
     println("Failed Subjects: $failed_count ")

     println("Distinctions: ")

     val length = marks.size
     var index = 0
     while (index < length){
     if (marks[index] > 70){
        println(marks[index])
     }
     index ++
     }
}
