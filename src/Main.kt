fun main() {
    val moscowPrices = mapOf("Маргарита" to 500.0, "Пепперони" to 600.0)
    val spbPrices = mapOf("Маргарита" to 480.0, "Пепперони" to 580.0)
    val novosibirskPrices = mapOf("Маргарита" to 450.0, "Пепперони" to 550.0)
    val sauces = mapOf("Томатный" to 30.0, "Чесночный" to 40.0)

    println("Выберите город:\n1 - Москва\n2 - Санкт-Петербург\n3 - Новосибирск")
    when (readLine()) {
        "1" -> {
            val moscow = PizzaMoscow(moscowPrices)
            moscow.selectPizza()
            moscow.showStatistics()
        }
        "2" -> {
            val spb = PizzaSPb(spbPrices)
            spb.selectPizza()
            spb.showStatistics()
        }
        "3" -> {
            val novosibirsk = PizzaNovosibirsk(novosibirskPrices, sauces)
            novosibirsk.selectPizza()
            novosibirsk.showStatistics()
        }
        else -> println("Неверный выбор города.")
    }
}