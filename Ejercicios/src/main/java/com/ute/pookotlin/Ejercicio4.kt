package com.ute.pookotlin
interface MetodoPago {
    val nombre: String
    fun procesarPago(monto: Double)
}
class PagoEfectivo : MetodoPago {
    override val nombre = "Efectivo"
    override fun procesarPago(monto: Double) {
        println("Procesando pago de $monto con dinero en efectivo de forma directa")
    }
}
class PagoTarjeta(val numeroTarjeta: String) : MetodoPago {
    override val nombre = "Tarjeta"
    override fun procesarPago(monto: Double) {
        println("Validando transaccion de $monto con la tarjeta numero $numeroTarjeta")
    }
}

class PagoTransferencia(val numeroCuenta: String) : MetodoPago {
    override val nombre = "Transferencia"
    override fun procesarPago(monto: Double) {
        println("Verificando deposito de $monto desde el numero de cuenta $numeroCuenta")
    }
}
fun main() {
    println("Ejercicio 4: Polimorfismo")

    val listaPagos: List<MetodoPago> = listOf(
        PagoEfectivo(),
        PagoTarjeta("1234567890"),
        PagoTransferencia("9876543210")
    )

    listaPagos.forEach { metodo ->
        println("Metodo de pago seleccionado: ${metodo.nombre}")
        metodo.procesarPago(75.25)
        println()
    }
}