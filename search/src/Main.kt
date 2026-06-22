fun main() {
    val numbers = mutableListOf(1,2,3,4,5,6,7,8,9,123,4,3,2,21,34,656,12,45,6)
    println(searchElement(5,numbers))
}
//or can be simply done by
private fun searchElement(searchElement : Int, numbers : MutableList<Int>) = numbers[numbers.binarySearch { searchElement }]
//    var low = 0
//    var high = numbers.size -1
//    var i = 0
//    while(low <= high)
//    {
//        i++
//        println(i)
//        val mid = (low+high)/2
//        val cmp = numbers[mid].compareTo(searchElement)
//
//        if (cmp<0)
//        {
//            low = mid + 1
//        }else if (cmp > 0)
//        {
//            high = mid -1
//        }else{
//            return numbers[mid]
//        }
//    }
//    return -1
