package org.example

fun myFunction(fname: String) {
    println(fname + " Doe")
}

fun myFunction2(fname: String, age: Int) {
    println(fname + " is " + age)
}

fun myFunctionAdd(x: Int): Int {
    return (x + 5)
}

fun myFunctionShorterReturnType(x: Int, y: Int) = x + y

fun main() {
    myFunction("John")
    myFunction("Jane")
    myFunction("Mike")

    myFunction2("John", 30)
    myFunction2("Jane", 25)
    myFunction2("Mike", 35)

    var result = myFunctionAdd(3)
    println(result)

    println(myFunctionShorterReturnType(3, 5))
}