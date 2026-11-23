package oop_164970_muhammadmuzakki.week11

fun String.addGreeting(): String {
    return "Hello $this"
}

fun String.repeatTime(n: Int): String {
    return this.repeat(n)
}