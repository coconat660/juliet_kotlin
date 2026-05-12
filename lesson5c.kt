open class animal {
    fun eat(){
        println("the animals eats")
    }

    open fun makeSound(){
         println("the animal makes sound")
    }
}
class Dog : animal() {
    override fun makeSound(){
         println("A dog barks")
    }
}
fun main(){
    var dog_object = Dog ()

    dog_object.eat()
    dog_object.makeSound()
}