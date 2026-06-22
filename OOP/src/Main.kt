fun main() {
}

abstract class Vehicle {
    abstract fun move()

    abstract fun stop()

}

class Car(var name: String, var color: String, val engine: String, val doors: Int) : Vehicle() {

    override fun move() {
        TODO("Not yet implemented")
    }

    override fun stop() {
        TODO("Not yet implemented")
    }
}


