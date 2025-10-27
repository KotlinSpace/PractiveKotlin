package org.example

var firstName1 = "John "
var lastName1 = "Doe"

var firstName = "John"
var lastName = "Doe"

fun main() {
//    Instead of concatenation, you can also use "string templates", which is an easy way to add variables and expressions inside a string.
    println("My name is $firstName $lastName")

//    Use Plus to concatenate two strings
    println(firstName1.plus(lastName1))

//    Kotlin If..Else Expressions
//    When using if as an expression, you must also include else (required).
    val time = 20
    val greeting = if (time < 18) {
        "Good day."
    } else {
        "Good evening."
    }
    println(greeting)

//    You can ommit the curly braces {} when if has only one statement:
    val time1 = 20
    val greeting1 = if (time1 < 18) "Good day." else "Good evening."
    println(greeting1)

//    Kotlin When -- Switch Statement Alternative
//    Instead of writing many if..else expressions, you can use the when expression, which is much easier to read.
//    It is used to select one of many code blocks to be executed:
    val day = 4
    val result = when (day) {
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"
        6 -> "Saturday"
        7 -> "Sunday"
        else -> "Invalid day."
    }
    println(result)

//    Kotlin Ranges
//    With the for loop, you can also create ranges of values with "..":
    for (chars in 'a'..'x') {
        println(chars)
    }
//    You can also create ranges of numbers.The first and last value is included in the range.:
    for (nums in 5..15) {
        println(nums)
    }
//    You can also use the in operator to check if a value exists in a range:
    val nums = arrayOf(2, 4, 6, 8)
    if (2 in nums) {
        println("It exists!")
    } else {
        println("It does not exist.")
    }

    val cars = arrayOf("Volvo", "BMW", "Ford", "Mazda")
    if ("Volvo1" in cars) {
        println("It exists!")
    } else {
        println("It does not exist.")
    }

    println(testFunction())
    println(testFunctionType2())

    println(myFunction(3, 5))
}

fun testFunction(): String {
    return "Test"
}

fun testFunctionType2() = "TestType2Function"

//If your function returns nothing, you can either:
fun printMessageType1() {
    println("Hello")
}
// or explicitly
fun printMessageType2(): Unit {
    println("Hello")
}

//In Kotlin, Unit is similar to void in Java, but with some key differences.
//Unit represents no meaningful value.
//It is used as the return type of functions that don’t return anything.
//Unlike Java’s void, Unit is a real type in Kotlin.

//Shorter Syntax for Return Values in Functions
//There is also a shorter syntax for returning values. You can use the = operator instead of return without specifying the return type. Kotlin is smart enough to automatically find out what it is:
fun myFunction(x: Int, y: Int) = x + y

