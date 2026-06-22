fun main() {
    val success = Result.Success("Success")
    val error = Result.Error("Failed")

    getData(success)
    getData(error)
}

fun getData(result: Result)
{
    when(result){
        is Result.Error -> result.showMessage()
        is Result.Success -> result.showMessage()
        is Result.Progress -> result.showMessage()
    }
}


sealed class Result(val message: String)
{
    fun showMessage(){
        println("$message")
    }
    class Success(message: String) : Result(message)
    class Error(message: String) : Result(message)
    class Progress(message: String): Result(message)
}

