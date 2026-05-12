fun main(){
    val name = "John,Mary,Alex,Grace,Amos"
    val subject_count = 5
    val marks = arrayOf(70,50,40,86,80)
//looping
    var total_score = 0
    val average = total_score / subject_count
    var pass_count = 0
    var fail_count = 0
    for (score in marks){
        total_score +=score 
        if (score <40){
            fail_count++
        }
        else {
            pass_count++
        }
    }

//Grading
    var award =" "
    if (average < 40){
        award = "Retake Required"
    }
    if else(average >=50 && average <= 100){
        award = "EXcellent"
    }
    if else(average >=80 && average <= 100){
        award = "Top Performer"
    }
    else{
        print("")
    }

    println("Student: $name")
    println("Total Marks: $total_score")
    println("Average: $average")
    println("Grade: $award")
    println("Passed Subjects: $pass_count")
    println("Failed Subjects: $fail_count ")


//Distinction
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