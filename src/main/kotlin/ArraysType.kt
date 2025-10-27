package org.example

val cars = arrayOf("Volvo", "BMW", "Ford", "Mazda")

fun main() {
    println(cars[0])
    cars[0] = "Opel"
    println(cars[0])

    println(cars.size)

    if ("Volvo" in cars) {
        println("It exists!")
    } else {
        println("It does not exist.")
    }

    println("Looping through array:")
    for (car in cars) {
        println(car)
    }

    var txt = "Hello World"
    println(txt[0]) // first element (H)
    println(txt[2]) // third element (l)

    var txtLenthTest = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    println("The length of the txt string is: " + txtLenthTest.length)

    var txt1 = "Hello World1"
    var txt2 = "Hello World"
    println(txt1.compareTo(txt2))  // Outputs 0 (they are equal)

    var txtStrFindStr = "Please locate where 'locate' occurs!"
    println(txtStrFindStr.indexOf("locate"))  // Outputs 7

    var txt5 = "It's alright"
    var txt6 = "That's great"
    println(txt5 + " " + txt6)

    var firstName = "John"
    var lastName = "Doe"
    println(firstName + " " + lastName)

    var firstName1 = "John "
    var lastName1 = "Doe"
    println(firstName1.plus(lastName1))

    var firstNameStrTemp = "John"
    var lastNameStrTemp = "Doe"
    println("My name is $firstNameStrTemp $lastNameStrTemp")

    val isKotlinFun: Boolean = true
    val isFishTasty: Boolean = false
    println(isKotlinFun)   // Outputs true
    println(isFishTasty)   // Outputs false

    val isKotlinFun1 = false
    val isFishTasty1 = true
    println(isKotlinFun1)   // Outputs true
    println(isFishTasty1)   // Outputs false

    val x = 10
    val y = 9
    println(x > y) // Returns true, because 10 is greater than 9
}