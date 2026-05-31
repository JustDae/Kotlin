package com.ute.pookotlin

class LibroTaller(
    val titulo: String,
    val autor: String,
    val anioPublicacion: Int,
    val numPaginas: Int
) {
    fun mostrarInfo() = "Titulo: '$titulo', Autor: $autor, Paginas: $numPaginas, anio: $anioPublicacion"
    fun esAntiguo() = anioPublicacion < 2000
}

fun main() {
    println("Ejercicio 1: Clase libro")

    val libro1 = LibroTaller("Cien anios de soledad", "Gabriel Garcia Marquez", 1967, 496)
    val libro2 = LibroTaller("El Psicoanalista", "John Katzenbach", 2002, 530)

    println(libro1.mostrarInfo())
    println("Es antiguo?: ${if (libro1.esAntiguo()) "si" else "no, es reciente"}\n")

    println(libro2.mostrarInfo())
    println("Es antiguo?: ${if (libro2.esAntiguo()) "si" else "no, es reciente"}")
}