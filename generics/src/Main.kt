import java.security.Principal

fun main() {
//    val footballPlayer = FootballPlayer("player 1")
//    val footballPlayer2 = FootballPlayer("player 2")
//
//    val footballTeam = Team<FootballPlayer>("Football team", mutableListOf(footballPlayer) )
//
//    footballTeam.addPlayer(footballPlayer2)

    val list = mutableListOf(1,2,3,4,"any",'a')

    val specifiedType = specifiedType<Int>(list)

    specifiedType.forEach{ println(it) }
}

//this class will now know that the entity should have relation to player class
class Team<T:Player>(val name: String, val players: MutableList<in T>)
//in makes it so sub classes can be used for the list and the OUT makes it so super class can be used in list
//{
//    fun addPlayer(player: T){
//        if (players.contains(player))
//        {
//            println("${player.name} is already in the ${this.name}")
//        }else{
//            players.add(player)//covariant (out) makes it so adding or removing items in list impossible
//            println("${player.name} is added in the ${this.name}")
//        }
//    }
//}

open class Player(val name: String)

class FootballPlayer(name: String): Player(name)

class TennisPlayer (name: String): Player(name)

inline fun <reified T> specifiedType(list: List<Any>): List<T>
{
    val specificList = mutableListOf<T>()
    for (element in list)
    {
        if (element is T)
        {
            specificList.add(element)
        }
    }
    return specificList
}