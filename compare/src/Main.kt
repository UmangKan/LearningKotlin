import kotlin.Comparable

fun main() {
    val phones = mutableListOf(
        Phone("Apple", 1000),
        Phone("Samsung", 1100),
        Phone("Redmi", 500)
        )

    phones.sorted().forEach{ println(it) }
    println("\n")
    phones.sortedWith(compareBy { it.price }).forEach{println(it)}
    println("\n")
    phones.sortedBy { it.price }.forEach{ println(it) }
}


data class Phone(val name: String, val price : Int) : Comparable<Phone>
{
    override fun compareTo(other: Phone): Int {
        return if (this.price > other.price)
        {
             1
        }else if (this.price<other.price){
            -1
        }else{
            0
        }
    }

}