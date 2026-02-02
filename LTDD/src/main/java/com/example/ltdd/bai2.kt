package com.example.ltdd

fun main() {
    val house1 = House(2, 3)
    println("Dien tich nha la ${house1.floorArea()}")
}

abstract class Dwelling {
    abstract fun floorArea(): Int
}

class House(val width: Int, val length: Int) : Dwelling() {
    override fun floorArea(): Int {
        return width * length
    }
}
