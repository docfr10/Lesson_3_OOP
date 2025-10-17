// Класс Car
class Car(
    // Конструктор класса - позволяет инициализировать
    // свойства класса в момент его создания
    val brand: String, val name: String
) {
    // Companion object - блок, который позволяет обращаться к
    // свойствам и методам класса
    // без создания объекта
    companion object {
        val wheels = 4

        fun checkWheels(): Int = wheels
    }

    // Свойство с поздней инициализацией
    lateinit var roof: String

    // Свойства класса - переменные внутри него
    var color: String = "None"

    // Блок init - Используется и вызывается после создания объекта класса
    init {
        println("Бренд - $brand, название - $name, цвет - $color")
    }

    // Второй блок init - Вызывается после вызова первого
    init {
        color = "White"
        println(color)
    }

    // Приватное свойство, к которому нельзя обратиться из объекта класса
    private var engine: Double = 1.5

    // Метод - функция внутри класса

    // Гетер - метод для получения значения свойства
    fun getEngine(): Double = engine

    // Сетер - метод для изменения значения свойства
    fun setEngine(engine: Double) {
        // Ключевое слово "this" для обращения к СВОЙСТВАМ класса
        this.engine = engine
    }

    // Переопределение системного метода toString
    override fun toString(): String {
        return "Свойства класса: ${this.brand}, " +
                "${this.name}, ${this.color}"
    }
}










