fun main() {
//    val user = User().apply {
//        firstName= "Alex"
//        lastName= "Honnald"
//        age= 23
//    }
//    val result = with(user)
//    {
//        firstName= "Alex"
//        lastName = "Honnald"
//        age = 24
//        this// last line of code will be returned
//    }
//    val user = User("Alex", "Honnal", 23).also { println(it) }

//    val user: User? = null
//
//    user?.run {
//        firstName= "Alex"
//        lastName = "Honnald"
//        age = 24
//    }

    var result: String? =null

    result?.let { println(it) }
}

data class User(var firstName: String, var lastName: String, var age: Int)
