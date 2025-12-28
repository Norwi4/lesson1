package ru.aske

import com.sun.tools.script.shell.Main
import sun.awt.www.content.audio.basic
import kotlin.text.compareTo

/**
 * @author Abaev Evgeniy
 */

fun main() {
    val name= "Kotlin"

    val number: Int = 10
    val pi: Double = 3.14
    val flag: Boolean = true


    println("Hello, " + name + "!")



    val c = sum(5, 5)
    println(c)

    for (i in 1..5) {
        println("i = $i")
    }



}

fun sum (a: Int, b: Int): Int = a + b

fun sum1 (a: Int, b: Int): Int {
    val max = if (a > b) a else b

    when (a) {
        1 -> println("sdfsdf")
        2 -> println("ну не везет")
        in 3..10 -> println("от 3 до 10")
        else -> {}
    }

    return a + b
}

fun num (a: Int) {
    println("num = $a")
}

fun collection() {
    val list = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    for (item in list) {
        println(item)
    }

    list.forEach {
        num(it)
    }

    list.forEach(::num)

    // изменяемая коллекция
    val list3 = mutableListOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    list3.add(8 , 11)

    val map1 = mapOf(
        1 to "one",
        2 to "two",
        3 to "three",
        42 to "four",
    )

    map1.forEach {
        key, value -> println("$key = $value")
    } // лямбда функции

    map1.get(42)

    val location1: Location = Location(12, 21)
    val location2: Location = Location(122, 221)

    val lat1 = location2.lat
    val lon1 = location2.lon

    val service: LocationService = LocationService()
    service.search(location2)

    // использование статических методов
    LocationService.search1(location1)

    val cat = Cat("cat")
    cat.eat()
    cat.may()
}


class LocationService  {

    fun search (location: Location) {
        println("search = $location")
    }

    fun search1 (location: Location) {
        println("search = $location")
    }

    fun search2 (location: Location) {
        println("search = $location")
    }

    // редко используется статические методы
    companion object {
        fun search1 (location: Location) {
            println("search = $location")
        }
    }
}

data class Location(
    val lat: Int,
    val lon: Int
)


open class Animal(val name: String) {

    open fun eat() {
        println("$name eat")
    }
}

class Cat(name: String) : Animal(name) {

    override fun eat() {
        println("$name кушает кошачий корм")
    }

    fun may() {
        println("$name may")
    }
}