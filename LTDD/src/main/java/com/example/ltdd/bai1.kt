package com.example.ltdd
fun main() {

    println("This is the text to print!")

    val age = 5
    println("Chuoi cua ban la ${age + 1}")

    myName()
    printBorder("SE", 3)

    val number = roll()
    println(number)

    dieuKien()
}

// Hàm in tên
fun myName() {
    println("Dinh Tran Thi Ngoc Huyen")
}

// Hàm có tham số
fun printBorder(border: String, times: Int) {
    repeat(times) {
        println(border)
    }
}

// Hàm trả về
fun roll(): Int {
    return (1..6).random()
}

// Điều kiện
fun dieuKien() {
    val number = roll()

    if (number > 4) {
        println("Number lon hon 4")
    } else {
        println("Number be hon 4")
    }

    when (number) {
        1 -> println("mot")
        2 -> println("hai")
        else -> println("khac")
    }
}
