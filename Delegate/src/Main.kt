fun main() {
    println("Hello World!")
}

class App : A by DelegateA(), B by DelegateB()
{
    override fun printA() {
        TODO("Not yet implemented")
    }

    override fun printB() {
        TODO("Not yet implemented")
    }
}


interface A{
    fun printA()
}

interface B{
    fun printB()
}

open class DelegateA() : A{
    override fun printA() {
        TODO("Not yet implemented")
    }
}

open class DelegateB() : B{
    override fun printB() {
        TODO("Not yet implemented")
    }
}