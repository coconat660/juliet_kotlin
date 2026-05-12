class Person {
    // variables-attributes/xtics of an object
    var name = "julz"
    var age = 20


    //metthods/functions - behavior or thingsan object can do 

    fun eat(){
        println("A person $name can eat")
    }

    fun speak (){
        println("A person $name can speak")
    }
}


fun main(){
    var person = Person()
    println(person.name)
    person.speak()
    person.eat()
}