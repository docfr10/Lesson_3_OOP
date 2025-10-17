// Абстрактный класс - не имеет реализации
// НЕ МОЖЕМ СОЗДАВАТЬ ОБЪЕКТЫ КЛАССА
// Нужен только для наследования другими классами
abstract class Shape {
    // Абстрактный метод - метод, который должен
    // быть переопределен в дочерних классах
    abstract fun area(): Double

    // Открытый метод - необязательно
    // переопределять в дочернем классе
    open fun describe() {
        println("Эта фигура имеет площадь ${area()}")
    }
}

// Родительский класс - тот, кого наследуют
// Дочерний класс - тот, кто наследует

// Абстрактный класс можно наследовать ЕДИНОЖДЫ
abstract class Example1

// Открытый класс - точно такой же по функционалу как и обычный, но его можно наследовать
open class Example2 {
    fun doSomething() {
        println("Do something")
    }
}

// Наследование одним классом другого
class Circle(private val radius: Double) : Shape() {
    // override - переопределение метода
    // родительского класса в дочернем
    override fun area(): Double {
        return Math.PI * radius * radius
    }
}

class Rectangle(
    private val width: Double,
    private val height: Double
) : Shape() {
    override fun area(): Double {
        return width * height
    }

    // Переопределение открытого метода родительского класса
    override fun describe() {
        println("Этот прямоугольник имеет площадь ${area()}")
    }
}




