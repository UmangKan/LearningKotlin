fun main() {

//    val myLambda = {a: Int -> println(a) }
//
//    add(3,5){
//        a: Int -> println(a)
//    }

    upperCase("hello"){
        it.uppercase()
    }
}

fun add (a : Int, b: Int, action: (Int) -> Unit)
{
    action(a+b)
}

fun upperCase ( str : String, upper : (String) -> String)
{
    val upperC = upper(str)
    println(upperC)
}