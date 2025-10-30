fun main (args: Array<String>) {
    val Flathead = Cat("Flathead", 7, 10)
    val Cupra = Cat("Cupra", 2, 7)

    Flathead.eat()
    Flathead.eat()

    repeat(4) {
        Cupra.walk()
    }

    println(Flathead)
    println(Cupra)
}