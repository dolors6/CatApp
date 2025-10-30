fun main (){
    println("Enter your name.")
    val name = readln()

    if (name != null)
        println("Hello $name! how many times do you want to display your name?")

        val times = readln().toInt()

        for (i in 1..times){
            println(name)
        }

}