package oop_164970_muhammadmuzakki.week12

class InsufficientFundsException(
    val amount: Double,
    val balance: Double
) : Exception("Attempted $amount, balance:  $balance")