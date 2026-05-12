fun main(){
    try {
        val result =10/0
        println(result)
    }
    catch(e:ArithmeticException) {
        println(e)
    }
}