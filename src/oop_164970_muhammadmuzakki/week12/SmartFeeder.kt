package oop_164970_muhammadmuzakki.week12

fun dispenseKibble(requestedGram: Int, availableGram: Int, isJammed: Boolean) : Int {
    require(requestedGram > 0) { "Requested kibble must weigh more than 0 grams!" }
    if (isJammed) {
        throw DispenserJamException()
    }
    return availableGram - requestedGram
}