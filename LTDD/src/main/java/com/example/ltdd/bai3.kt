package com.example.ltdd

fun main() {
    listDemo()
    setDemo()
    mapDemo()
    lambdaDemo()
    elvisDemo()
}

// LIST
fun listDemo() {
    val numbers = listOf(1, 2, 3, 4)

    for (item in numbers) {
        println(item)
    }

    var index = 0
    while (index < numbers.size) {
        println("Hello")
        index++
    }
}

// SET
fun setDemo() {
    val set1 = setOf(1, 2, 3)
    val set2 = setOf(3, 4, 5)
    println("Giao hai set la: ${set1.intersect(set2)}")
}

// MAP
fun mapDemo() {
    val peopleAges = mutableMapOf(
        "Ngoc Huyen" to 20,
    )
    println(peopleAges)
}

// LAMBDA
fun lambdaDemo() {
    val triple: (Int) -> Int = { a -> a * 3 }
    println(triple(5))
}

// ELVIS
fun elvisDemo() {
    var quantity: Int? = null
    quantity = 5
    val result = quantity ?: 0
    println(result)
}
