class Car(name: String, var model: String, var color: String, var doors: Int) {

    var name = name.trim()
    fun move() {
        println("$name moves forward")
    }

    fun stop() {
        println("$name has stopped moving")
    }
}

class User(var name: String, var lastName: String = "default", var age: Int = 0) {
    init {
        println("$name created")
    }
    //lateinit var favMovie: String //makes it so the variable can be initialized later
}

class Calculator() {
    // comp obj can be used to call function without creating new object
    companion object {
        fun sum(a: Int, b: Int): Int {
            return a + b
        }
    }
}

object Database {//USed for singleton
init {
    println("Database created")
}


    }

enum class Direction(var direction: String, var degree: Int) {
    NORTH("north", 22),
    SOUTH("south", 33),
    EAST("east", 44),
    WEST("west", 55);

    fun printData() {
        println("data=$direction and $degree")
    }
}