package oop_164970_muhammadmuzakki.week12

fun dispenseKibble(requestedGram: Int, availableGram: Int, isJammed: Boolean) : Int {
    require(requestedGram > 0) { "Requested kibble must weigh more than 0 grams!" }
    if (isJammed) {
        throw DispenserJamException()
    }
    if (requestedGram > availableGram) {
        throw FoodEmptyException(requestedGram, availableGram)
    }
    println("Kibble dispensed!")
    return availableGram - requestedGram
}

fun main() {
    println("=== TEST SMART FEEDER ===")
    var currentKibbleStock = 50
}