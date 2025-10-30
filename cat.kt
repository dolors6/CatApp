class Cat (val name: String, var age: Int, var weight: Int) {

    fun walk() {
        weight--
        println ("$name is walking!")
    }
    fun eat() {
        weight += 1
        println("$name is eating and now weighs $weight.")
    }
    fun toString() : String {
        return "Name: $name Age: $age Weight: $weight"
    }
}