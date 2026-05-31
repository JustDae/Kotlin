package com.ute.pookotlin
class ProductoInventario(
    val codigo: String,
    val nombre: String,
    precioInicial: Double,
    stockInicial: Int
) {
    private var precio: Double = if (precioInicial >= 0.0) precioInicial else 0.0
    private var stock: Int = if (stockInicial >= 0) stockInicial else 0

    fun consultarPrecio() = precio
    fun consultarStock() = stock

    fun aumentarStock(cantidad: Int) {
        if (cantidad > 0) stock += cantidad
    }

    fun disminuirStock(cantidad: Int) {
        if (cantidad > 0 && stock - cantidad >= 0) stock -= cantidad
    }

    fun cambiarPrecio(nuevoPrecio: Double) {
        if (nuevoPrecio >= 0.0) precio = nuevoPrecio
    }
}

fun main() {
    println("Ejercicio 2: Encapsulamiento")

    val producto = ProductoInventario("P001", "Laptop", 800.0, 10)

    producto.aumentarStock(5)
    println("Stock despues de aumentar: ${producto.consultarStock()}")

    producto.disminuirStock(3)
    println("Stock despues de disminuir: ${producto.consultarStock()}")

    producto.disminuirStock(20)
    println("Stock intentando dejar en negativo: ${producto.consultarStock()}")

    producto.cambiarPrecio(850.0)
    println("Precio actualizado: ${producto.consultarPrecio()}")

    producto.cambiarPrecio(-10.0)
    println("Precio intentando dejar en negativo: ${producto.consultarPrecio()}")
}