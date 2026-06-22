fun main() {

    val maxValue = getMax(5, 9, 1)
    println(maxValue)

    sendMessage("Umang", "bruh")

    val summation = sum(3,5,6,7,3,2,20)

    println(summation)
}

fun getMax(a: Int, b: Int) = if (a > b) a else b//it can be written like this too if it is only one line

fun getMax(a: Double, b: Double) = if (a > b) a else b

fun getMax(a: Int, b: Int, c: Int): Int {
    return if (a >= b && a >= c) {
        a
    } else if (b >= a && b >= c) {
        b
    } else {
        c
    }
}

fun sendMessage(name:String, message: String = "hi"){
    println("$name says $message")
}

fun sum(vararg numbers: Int): Int //vararg can be used to declare indefinite parameter variables
{
    var result = 0
    for (number in numbers)
    {
        result += number
    }
    return result
    //also can be done by number.forEach
}


//fun getMax(a: Int, b: Int): Int {
//    val max = if (a > b) a else b
//    return max;
//}