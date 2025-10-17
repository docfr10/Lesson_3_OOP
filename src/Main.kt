fun main() {
    // Переменные класса - объекты класса
    val honda = Car("Honda", "Civic")
    val bmw = Car(name = "Series 5", brand = "BMW")
    val lada = Car(brand = "Lada", name = "Vesta")
    // Обращение и изменение свойств класса НАПРЯМУЮ
    lada.color = "Black"
    // Обращение и изменение свойств класса ЧЕРЕЗ МЕТОДЫ КЛАССА
    honda.setEngine(2.0)
    println(honda.getEngine())
    println(Car.checkWheels())
    println(bmw.toString())
    // Обращение к lateinit свойству БЕЗ его инициализации влечет за собой
    // ошибку отсутствия инициализации
    bmw.roof = "Yes"
    println(bmw.roof)

    // Использование перечислений
    var direction = Direction.NORTH
    direction = Direction.WEST

    when (direction) {
        Direction.NORTH -> println(Direction.NORTH)
        Direction.SOUTH -> println(Direction.SOUTH)
        Direction.EAST -> println(Direction.EAST)
        Direction.WEST -> println(Direction.WEST)
    }

    val circle = Circle(3.0)
    circle.describe()

    val rectangle = Rectangle(3.0, 6.0)
    rectangle.describe()

    val button = Button()
    button.focus()
    button.click()
    button.showOff()

    // Создание объекта дата класса
    val user = User(1, "John")

    val human = Human()
}












