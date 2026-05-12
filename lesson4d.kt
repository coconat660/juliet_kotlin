fun main (){
add(2,3)
sub(20,10)
div(72,9)
mult(8,9)
mod(5,2)
}
fun add(num1: Int, num2: Int){
    val ans = num1 + num2
    println("the sum is $ans")
}
fun sub(num1: Int, num2: Int){
    val ans = num1 - num2
    println("the difference is $ans")
}
fun div(num1: Int, num2: Int){
    val ans = num1 / num2
    println("the division is $ans")
}
fun mult(num1: Int, num2: Int){
    val ans = num1 * num2
    println("the product is $ans")
}
fun mod(num1: Int, num2: Int){
    val ans = num1 % num2
    println("the module is $ans")
}