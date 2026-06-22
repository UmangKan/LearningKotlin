fun main() {
//    for (i in 1..10) // the ".." is used to define range, it includes the final number
//    {
//        println("i = $i")
//    }

//    for(i in 1 until 10) // until is for range but wont include the final number
//    {
//        println("i = $i")
//    }
//
//    for (i in 10 downTo 1) // backwards iteration
//    {
//        println(i)
//    }
//
//    for (i in 1..10 step 2) { // to give steps
//        println(i)
//    }

    var number = 1
    var lastNumber = 20
    var evenNumberCounter = 0

    while (number <= lastNumber)
    {
        number++

        if (!isEven(number))
        {
            continue
        }
        evenNumberCounter++
        println(number)
    }
    println("The total even numbers are $evenNumberCounter")

}

fun isEven(number : Int) = (number % 2) ==0