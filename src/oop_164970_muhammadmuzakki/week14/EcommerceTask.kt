package oop_164970_muhammadmuzakki.week14

import java.io.File
import java.io.FileWriter

interface OrderRepository {
    fun saveOrder(itemName: String, finalPrice: Double, customerType: String)
}

class CsvOrderRepository(private val fileName: String = "orders.csv") : OrderRepository {
    override fun saveOrder(itemName: String, finalPrice: Double, customerType: String) {
        FileWriter(File(fileName), true).use { writer ->
            writer.append("$itemName, $finalPrice, $customerType\n")
        }
    }
}

interface NotificationService {
    fun sendNotification(message: String)
}

class EmailNotifier : NotificationService {
    override fun sendNotification(message: String) {
        println("Email terkirim: $message")
    }
}

interface PricingStrategy {
    val typeName: String
    fun calculate(price: Double): Double
}

class RegularPricing : PricingStrategy {
    override val typeName: String = "REGULAR"
    override fun calculate(price: Double): Double = price
}

class VipPricing : PricingStrategy {
    override val typeName: String = "VIP"
    override fun calculate(price: Double): Double = price * 0.90
}

class SafeOrderProcessor(
    private val repo: OrderRepository,
    private val notifier: NotificationService
) {
    fun processOrder(itemName: String, basePrice: Double, strategy: PricingStrategy) {
        val finalPrice = strategy.calculate(basePrice)

        println("Memproses pesanan $itemName seharga $finalPrice")
        repo.saveOrder(itemName, finalPrice, strategy.typeName)
        notifier.sendNotification("Pesanan $itemName Anda telah dikonfirmasi!")
    }
}

fun main() {
    val processor = SafeOrderProcessor(CsvOrderRepository(), EmailNotifier())
    processor.processOrder("Mechanical Keyboard", 1000000.0, RegularPricing())
    processor.processOrder("Gaming Mouse", 500000.0, VipPricing())
}