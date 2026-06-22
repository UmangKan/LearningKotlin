fun main() {
//    val users = mutableMapOf<Int, String>(1 to "Manti", 2 to "Alex")
//    users[3] = "pois"
//    users.remove(2)
//    users.forEach { t, u ->
//        println("$t and $u")
//    }

    //flatten
//    val list = listOf(setOf(1, 2, 3), setOf(4, 5, 6), setOf(7, 8, 9))

//    for (items in list)
//    {
//        for (item in items)
//        {
//            println(item)
//        }
//        println("\n")
//    }

//    val listFlat = list.flatten()
//
//    for (item in listFlat)
//    {
//        println(item)
//    }

    val stringNumbers = mutableListOf("one", "two", "three")
    val plusNumber = stringNumbers + "Four"
    val minusList = stringNumbers - listOf("one")

    println(plusNumber)
    println(minusList)

    println( plusNumber.groupBy { it.first().uppercase()})

    println(plusNumber.groupBy(keySelector = { it.first()}, valueTransform = {it.uppercase()}))

//    println(stringNumbers.joinToString())
//
//    val statement = StringBuffer("the numbers are:")
//
//    println(stringNumbers.joinTo(statement))
//
//    val numbers = (1 .. 100).toList()
//
//    println(numbers.joinToString(limit = 15, truncated = "..."))
//

//    val mapNumbers = mapOf("key 1" to 1, "key 2" to 2, "key 101" to 101)
//
//    val filteredMap = mapNumbers.filter { it.key.endsWith("1") && it.value.equals(101) }
//
//    println(filteredMap)
//
//    val filteredIndex = stringNumbers.filterIndexed { index, s -> (index !=0 ) && (s.length<5)}

    println(plusNumber)
}


