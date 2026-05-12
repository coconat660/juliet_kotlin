class Square (){
    var width = 10
    var height = 10

    fun calArea(){
    var area = width * height
    println("area is $area")
    }


    fun calPerimeter (){
        var perimeter = width + height
        println("perimeter is $perimeter")
    }
}
fun main (){
        var square = Square()
        square.calArea()
        square.calPerimeter()
}