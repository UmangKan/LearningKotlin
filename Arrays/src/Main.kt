import java.awt.Color

fun main() {
//    val list = arrayOf(1, 4, 6, 2, 456, 1000, 0)
//    val max = minAndMax(list)
//    val min = minAndMax(list, false)
//
//    println("the max number is $max and the min number is $min")

//    var car1 = Car("corvette", "c7", "Red", 2)
//
//    println("car name = ${car1.name}")
//    car1.move()
//
//    val user = User("ajor", "posh", 22)
//    val user2 by lazy {// lazy init means it will only be initialized after it is called saving memory
//        User("Anush", "posh", 22)
//    }
//    println(user2.name)
//
//    user.favMovie = "Dhoom"
//
//    println("User has ${user.name}, ${user.lastName}, ${user.age}, ${user.favMovie}")


//    val result = Calculator.sum(4, 10)
//    println(result)

//    println(Database)

//    for (direction in Direction.entries)
//    {
//        println(direction)
//    }

//    println(Direction.NORTH.direction)
//    Direction.WEST.printData()

//    val direction = Direction.valueOf("EAST")
//
//    when (direction) {
//        Direction.EAST -> println("the direction is east")
//        Direction.NORTH -> println("the direction is north")
//        Direction.SOUTH -> println("the direction is south")
//        Direction.WEST -> println("the direction is west")
//    }

    val listView = ListView(arrayOf("Kon", "Ichi", "Ruk"))

    listView.ListViewItems().displayItem(2)
}

fun maxNumber(numbers: Array<Int>): Int {
    var max = numbers[0]
    for (number in numbers) {
        if (number > max) {
            max = number
        }
    }
    return max
}

fun minNumber(numbers: Array<Int>): Int {
    var min = numbers[0]
    for (number in numbers) {
        if (number < min) {
            min = number
        }
    }
    return min
}

fun minAndMax(numbers: Array<Int>, searchMax: Boolean = true): Int {
    var max = numbers[0]
    var min = max
    if (searchMax) {
        for (number in numbers) {
            if (number > max) {
                max = number
            }
        }
        return max
    } else {
        for (number in numbers) {
            if (number < min) {
                min = number
            }
        }
        return min
    }

}

class ListView(val items : Array<String>)
{
    inner class ListViewItems(){

        fun displayItem(position : Int){
            println(items[position])

        }
    }
}







