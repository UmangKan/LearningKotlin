fun main() {
//    var number = 22;
//
//    val maxNumber: Int = Int.MAX_VALUE;
//    val minNumber: Int = Int.MIN_VALUE;
//
//    println("the max integer in kotlin is $maxNumber and the min is $minNumber")
//
//    val largeNumber = 35L
//
//    val floatNumber = 2.6f //use f to declare a float or else will be double
//
//    val charValue = 'a'
//
//    var name:String //to make only initialize variable

//    val number = 221
//    val remainder = number % 2
//    if (remainder == 0) {
//        println("The number is even.")
//    }else{
//        println("The number is odd.")
//    }
//
//    if (number > 0) println("The number is positive.") else println("The number is negative.")
//    Can write if else in one single line if there is only single outputs

//    if (number > 22 && remainder == 0) {
//        println("The number is even. and greater than 22")
//    } else {
//        println("The number is odd.")
//    }

    var text : String? = "the variable is not null" //? allows nullable types

    /**if (text != null)// to check length of nullable first need to check if null
    {
        println(text.length)
    }
    **/

    println(text?.length) // the ? is a safe call operator to shorten null checking
    //println(text!!.length)// will give null exception if it is null

    val text2 = text ?: "The variable is null" //will assign the text value if not null to text2 else assign the given message

    println(text2)



}