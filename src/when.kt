fun main() {
    println("Enter your name:")
    val name = readln()
    println("Nice to meet you $name!, Now enter your grade result:")

    val grade = readln().toInt()

when (grade) {
    in 70..100 -> println("A - 70-100")
    in 60..69 -> println("B - 60-69")
    in 50..59 -> println("C - 50-59")
    in 40..49 -> println("D - 40-49")
    in 30..39 -> println("E - 30-39")
    in 0..29 -> println("F - 0-29")
    else -> println("Error - invalid percentage")
}

}