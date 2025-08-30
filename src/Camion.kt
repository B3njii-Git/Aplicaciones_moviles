// Camion.kt
class Camion(
    patente: String,
    peso: Double,
    capacidad: Double,
    val distancia: Double
) : TransporteCarga(patente, peso, capacidad) {

    init {
        require(distancia > 0) { "La distancia debe ser mayor a 0" }
    }

    override fun calcularCostoEnvio(): Double {
        return (peso * 0.5) + (distancia * 0.1) + 100
    }

    override fun mostrarInformacion(): String {
        return "Camión - " + super.mostrarInformacion() + ", Distancia: $distancia km"
    }
}