package org.example

import kotlinx.coroutines.*
import kotlinx.coroutines.Dispatchers.Default
import kotlinx.coroutines.Dispatchers.Main
import kotlin.concurrent.thread
import kotlin.io.encoding.Base64


fun main() {// executed on main thread
    println("Hello World!")

    val handler = CoroutineExceptionHandler { _, exception ->
        println("Error in one of the children:${exception.message}")
    }

    val start = System.currentTimeMillis()
    val parentJob = CoroutineScope(Default).launch {


            val job1 = launch {
                println(getData1(Thread.currentThread().name))
            }
            job1.join()
            val job2 = launch {
                println(getData2(Thread.currentThread().name))
            }
            job2.join()


    }
    println("Total time : ${System.currentTimeMillis() - start}")

    runBlocking {
        parentJob.join()
    }
    parentJob.invokeOnCompletion {
        it?.let {
            println("parent job failed : ${it.message}")

        }
            ?: println("Parent job succeeded ")
    }
    println("Total time : ${System.currentTimeMillis() - start}")


    println("The main Thread: ${Thread.currentThread().name}")
}

private suspend fun getData1(threadName: String): String {
    println("Fake work starts ${Thread.currentThread().name}")
    delay(2000)
    println("Fake work ends ${Thread.currentThread().name}")
    return "Result 1"
}

private suspend fun getData2(threadName: String): String {
    withContext(Main){
        //add code to update main thread from a sub thread
    }
    println("Fake work2 starts ${Thread.currentThread().name}")
    delay(2000)
    println("Fake work2 ends ${Thread.currentThread().name}")
    return "Result 2"
}
