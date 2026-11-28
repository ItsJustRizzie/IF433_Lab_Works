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

    println("\n=== MORNING SCHEDULE ===")
    try {
        currentKibbleStock = dispenseKibble(
            80,
            currentKibbleStock,
            false
        )
        println("Amount of kibble left: $currentKibbleStock grams")
    } catch (e: DispenserJamException) {
        println("[MECHANICAL FAILURE] ${e.message}")
    } catch (e: FoodEmptyException) {
        println("[STOCK WARNING] ${e.message}")
    } catch (e: Exception) {
        println("[GENERIC ERROR] ${e.message}")
    } finally {
        println("Morning Checking Cycle Finished.")
    }

    println("\n=== AFTERNOON SCHEDULE ===")
    runCatching {
        dispenseKibble(
            30,
            1000,
            false
        )
    }
        .onSuccess { newStock ->
            currentKibbleStock = newStock
            println("Current kibble stock: $currentKibbleStock")
        }
        .onFailure { exception ->
            println("Something went wrong. ${exception.message}")
            println("Optional: Give chicken jerky to your pet manually.")
        }
}