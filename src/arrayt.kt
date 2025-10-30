fun main (){
    val artists = arrayOf("Odeal", "Dolor's", "Brandy", "KWN", "Chris Brown", "Michael Jackson")

    val a = println("Input an artist name:")

    var guess = readln()

    while (guess !in artists) {
        println("Incorrect artist. $a")
        guess = readln()

    }
    if (guess in artists) {
        println("Wow how did you know?! $guess is one of the greatest in music! You are correct you guessed the right artist")
    }
}