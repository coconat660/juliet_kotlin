fun main(){
    val marks =67

    when {
        marks in 0..30 -> println("you failed")
        marks in 30..50 -> println("average")
        marks in 50..70 -> println("above average")
        marks in 70..100-> println("you passed")
        else->println("invalid marks")
    }
}