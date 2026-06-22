fun main() {

    val account = Account("Joseph")
    account.deposit(500)
    println(account.calculateBalance())
    account.withdraw(400)
    println(account.calculateBalance())
}

class Account(var accountName: String,){

    private var balance = 0
    private var transaction= mutableListOf<Int>()
    fun deposit(amount: Int){
        if (amount>0){
            transaction.add(amount)
            balance += amount
            println("You have deposited $amount, account balance is ${this.balance}")
        }else{
            println("Please put valid amount")
        }

    }

    fun withdraw(amount: Int){
        if (amount>0)
        {
            if (balance>amount){
                transaction.add(amount)
                balance -= amount
                println("You have deposited $amount, account balance is ${this.balance}")
            }else{
                println("Insufficient balance")
            }
        }else{
            println("Please put valid amount")
        }
    }

    fun calculateBalance():Int{
        return balance
    }
}