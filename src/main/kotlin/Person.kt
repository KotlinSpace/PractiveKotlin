package org.example

class Person(val name: String) {
    fun greet() {
        println("Hello, $name!")
    }
}

fun main() {
    val deepak = Person("Deepak")
    deepak.greet()
}