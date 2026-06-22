import java.awt.Color

fun main() {


    val loginButton = Button("Login", 123) {

    }
    val signUpButton = Button("Sign Up", 456){
        
    }


}

//use data keyword to have auto implementation of hash, to string and equals
data class User(val name:String, val age: Int)

interface Engine{
    fun startEngine()
}

class Car(val name: String, val color: String) : Engine{
    override fun startEngine() {
        println("$name engine has turned on")
    }
}

class Button(val text: String, val id: Int, onClickListener: () -> Unit ){

}



interface onClickListener{
    fun onClick()
}