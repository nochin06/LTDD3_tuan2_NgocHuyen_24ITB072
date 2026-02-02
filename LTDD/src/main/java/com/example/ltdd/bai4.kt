package com.example.ltdd

fun main() {
    val direction = Direction.NORTH
    println("Huong: $direction")

    exceptionDemo()
}

// ENUM
enum class Direction {
    NORTH, SOUTH, EAST, WEST
}

// EXCEPTION
fun exceptionDemo() {
    try {
        val x = 100 / 0
    } catch (e: Exception) {
        println("Error!!")
    }
}
