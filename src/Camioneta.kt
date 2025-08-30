// Camioneta.kt
class Camioneta(
    patente: String,
    peso: Double,
    capacidad: Double,
    val urbano: Boolean
) : TransporteCarga(patente, peso, capacidad) {

    override fun calcularCostoEnvio(): Double {
        val costoBase = peso * 0.8 + 50
        return if (urbano) costoBase * 1.2 else costoBase
    }

    override fun mostrarInformacion(): String {
        val zona = if (urbano) "Urbano" else "Interurbano"
        return "Camioneta - " + super.mostrarInformacion() + ", Zona: $zona"
    }
}