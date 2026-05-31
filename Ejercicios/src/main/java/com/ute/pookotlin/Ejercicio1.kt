package com.ute.pookotlin

class LibroBiblio(
    val id: Int,
    val titulo: String,
    val autor: String
) {
    var disponible: Boolean = true
}

class Biblio {
    private val listaLibros = mutableListOf<LibroBiblio>()

    fun registrarLibro(libro: LibroBiblio) {
        listaLibros.add(libro)
    }

    fun listarDisponibles() = listaLibros.filter { it.disponible }

    fun buscarPorTitulo(titulo: String) =
        listaLibros.find { it.titulo.equals(titulo, ignoreCase = true) }

    fun prestarLibro(id: Int): Boolean {
        val libro = listaLibros.find { it.id == id }
        if (libro != null && libro.disponible) {
            libro.disponible = false
            return true
        }
        return false
    }

    fun devolverLibro(id: Int): Boolean {
        val libro = listaLibros.find { it.id == id }
        if (libro != null && !libro.disponible) {
            libro.disponible = true
            return true
        }
        return false
    }
}

fun main() {
    println("Ejercicio 5: Sistema de biblioteca")

    val biblioteca = Biblio()

    val libro1 = LibroBiblio(1, "Don Quijote", "Miguel de Cervantes")
    val libro2 = LibroBiblio(2, "Cien anos de soledad", "Gabriel Garcia Marquez")

    biblioteca.registrarLibro(libro1)
    biblioteca.registrarLibro(libro2)

    println("Libros disponibles al inicio:")
    biblioteca.listarDisponibles().forEach { println("${it.id} - ${it.titulo} por ${it.autor}") }
    println()

    val busqueda = biblioteca.buscarPorTitulo("Don Quijote")
    if (busqueda != null) {
        println("Libro encontrado: ${busqueda.titulo}")
    }
    println()

    if (biblioteca.prestarLibro(1)) {
        println("Libro 1 prestado con exito")
    } else {
        println("No se pudo prestar el libro 1")
    }

    if (biblioteca.prestarLibro(1)) {
        println("Libro 1 prestado con exito")
    } else {
        println("No se pudo prestar el libro 1 porque ya esta prestado")
    }
    println()

    println("Libros disponibles actualizados:")
    biblioteca.listarDisponibles().forEach { println("${it.id} - ${it.titulo}") }
    println()

    if (biblioteca.devolverLibro(1)) {
        println("Libro 1 devuelto con exito")
    } else {
        println("No se pudo devolver el libro 1")
    }

    if (biblioteca.devolverLibro(1)) {
        println("Libro 1 devuelto con exito")
    } else {
        println("No se pudo devolver el libro 1 porque ya estaba disponible")
    }
}