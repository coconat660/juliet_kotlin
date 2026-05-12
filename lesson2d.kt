fun main(){
    val marks = 60
    if (marks>0 && marks<30){
        println("failed")
    }
    else if(marks>=30 && marks <50){
        println("Average")
    }
    else if (marks>50 && marks <=70){
        println("Above average")
    }
    
    else if(marks>70 && marks<=100){
        println("passed")
    }
    else{
        println("invalid marks")
    }
}