class Cat (nameIn: String, ageIn: Int, weightIn: Int) {

val name: String
var age: Int
var weight: Int

init {
    name = nameIn
    age = ageIn
    weight = weightIn }

    fun walk(){
        weight--
    }
    fun eat(){
        weight++
    }
    override fun toString(): String {
        return "Name: $name, Age: $age, Weight: $weight"
    }
}