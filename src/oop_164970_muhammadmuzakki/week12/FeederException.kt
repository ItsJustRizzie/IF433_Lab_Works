package oop_164970_muhammadmuzakki.week12

sealed class FeederException(msg: String) : Exception(msg)

class FoodEmptyException(requested: Int, available: Int) : FeederException("Not enough kibbles! Requested: $requested, Available: $available")

class DispenserJamException : FeederException("Dispenser Jammed!")