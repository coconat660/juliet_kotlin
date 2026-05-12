fun main(){
    var names =arrayOf("juliet","cate","John","james")
    println(names[2])

    for (name in names){
        println(name)
    }
    var subjects =("5")
    for (subject in subjects){
        println(subject)
    }
    var marks =arrayOf(40,50,60,70,80,)
    println(marks)

    for(mark in marks){
        println(mark[0])
    }
    val grades = arrayOf("A","B","C","Fail")
    println(grades)

    for(grade in grades){
        println(grade)
    }

    var total = 100
    if(marks >= 70){
        println("A")
    }
    else if(marks >= 60){
        println("B")
    }
    else if(marks>=50){
        println("C")
    }
    else{
        println(Fail)
    }

    var mkabv = 70
    while (mkabv <= 70){
        if(mkabv == 70)
        println(mkabv)
    }




     var year = 2000
    while(year <= 2025){
        if(year % 2==0){
            println(year)
        }   
    year +=1 
    }
}