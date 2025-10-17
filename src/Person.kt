class Person {
    // Модификаторы доступа - определить где можно использовать классы, методы, свойства

    // Public - модификатор доступа по умолчанию, доступен везде
    public var id: Int = 0

    // Private - модификатор доступа, запрещающий использование везде кроме внутри класса
    private var name: String = "Example"

    // Protected - модификатор доступа, доступно только внутри класса или в наследниках
    protected var age: Int = 0

    // Internal - модификатор доступа, доступно только в рамках одного модуля
    internal var address: String = ""
}

internal class Human()