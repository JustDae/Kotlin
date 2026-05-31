package com.ute.pookotlin

class LibroBiblio(
    val id: Int,
    val titulo: String,
    val autor: String
) {
    private var disponible: Boolean = true

    fun estaDisponible() = disponible

    fun fijarDisponible(estado: Boolean) {
        disponible = estado
    }
}

class Biblio {
    private val listaLibros = mutableListOf<LibroBiblio>()

    fun registrarLibro(libro: LibroBiblio) {
        listaLibros.add(libro)
        println("Libro '${libro.titulo}' registrado con exito")
    }

    fun listarDisponibles() = listaLibros.filter { it.estaDisponible() }

    fun buscarPorTitulo(titulo: String) =
        listaLibros.find { it.titulo.equals(titulo, ignoreCase = true) }

    fun prestarLibro(id: Int): Boolean {
        val libro = listaLibros.find { it.id == id }
        if (libro != null && libro.estaDisponible()) {
            libro.fijarDisponible(false)
            return true
        }
        return false
    }

    fun devolverLibro(id: Int): Boolean {
        val libro = listaLibros.find { it.id == id }
        if (libro != null && !libro.estaDisponible()) {
            libro.fijarDisponible(true)
            return true
        }
        return false
    }
}

fun main() {
    val biblioteca = Biblio()
    var salir = false

    while (!salir) {
        println("=== SYSTEMA DE BIBLIOTECA ===")
        println("1. Registrar libro")
        println("2. Listar libros disponibles")
        println("3. Prestar libro")
        println("4. Devolver libro")
        println("5. Buscar libro por titulo")
        println("6. Salir")
        print("Seleccione una opcion: ")

        val opcion = readlnOrNull()?.toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                print("Ingrese ID del libro (numero): ")
                val id = readlnOrNull()?.toIntOrNull() ?: 0
                print("Ingrese titulo del libro: ")
                val titulo = readlnOrNull() ?: ""
                print("Ingrese autor del libro: ")
                val autor = readlnOrNull() ?: ""
                biblioteca.registrarLibro(LibroBiblio(id, titulo, autor))
            }
            2 -> {
                println("\nLibros disponibles:")
                val disponibles = biblioteca.listarDisponibles()
                if (disponibles.isEmpty()) {
                    println("No hay libros disponibles en este momento")
                } else {
                    disponibles.forEach { println("${it.id} - ${it.titulo} por ${it.autor}") }
                }
            }
            3 -> {
                print("Ingrese el ID del libro que desea prestar: ")
                val id = readlnOrNull()?.toIntOrNull() ?: 0
                if (biblioteca.prestarLibro(id)) {
                    println("Libro prestado con exito")
                } else {
                    println("No se pudo prestar el libro, ya esta prestado o no existe")
                }
            }
            4 -> {
                print("Ingrese el ID del libro que desea devolver: ")
                val id = readlnOrNull()?.toIntOrNull() ?: 0
                if (biblioteca.devolverLibro(id)) {
                    println("Libro devuelto con exito")
                } else {
                    println("No se pudo devolver el libro, ya estaba disponible o no existe")
                }
            }
            5 -> {
                print("Ingrese el titulo del libro a buscar: ")
                val titulo = readlnOrNull() ?: ""
                val encontrado = biblioteca.buscarPorTitulo(titulo)
                if (encontrado != null) {
                    val estado = if (encontrado.estaDisponible()) "disponible" else "prestado"
                    println("Libro encontrado: ${encontrado.titulo} - Autor: ${encontrado.autor} - Estado: $estado")
                } else {
                    println("No se encontro ningun libro con ese titulo")
                }
            }
            6 -> {
                println("Saliendo del sistema")
                salir = true
            }
            else -> println("Opcion invalida, intente de nuevo")
        }
        println()
    }
}