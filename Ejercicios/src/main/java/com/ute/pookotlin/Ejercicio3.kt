package com.ute.pookotlin

open class Vehiculo(val combo: String, val modelo: String, val anio: Int) {
    open fun mostrarDatos() = "Marca: $combo, modelo: $modelo, ano: $anio"
}

class Auto(
    marca: String,
    modelo: String,
    anio: Int,
    val numPuertas: Int
) : Vehiculo(marca, modelo, anio) {
    override fun mostrarDatos() = "${super.mostrarDatos()}, puertas: $numPuertas"
}

class Motocicleta(
    marca: String,
    modelo: String,
    anio: Int,
    val cilindrada: Int
) : Vehiculo(marca, modelo, anio) {
    override fun mostrarDatos() = "${super.mostrarDatos()}, cilindrada: ${cilindrada}cc"
}

fun main() {
    println("Ejercicio 3: Herencia")

    val miAuto = Auto("Toyota", "Corolla", 2020, 4)
    val miMoto = Motocicleta("Yamaha", "R1", 2022, 1000)

    println(miAuto.mostrarDatos())
    println(miMoto.mostrarDatos())
}