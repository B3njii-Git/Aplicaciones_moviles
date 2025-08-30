// Drone.kt
class Drone(
    patente: String,
    peso: Double,
    capacidad: Double,
    val velocidad: Double
) : TransporteCarga(patente, peso, capacidad) {

    init {
        require(velocidad in 1.0..120.0) { "La velocidad debe estar entre 1 y 120 km/h" }
    }

    override fun calcularCostoEnvio(): Double {
        return (peso * 2.0) + (velocidad * 0.5) + 30
    }

    override fun mostrarInformacion(): String {
        return "Drone - " + super.mostrarInformacion() + ", Velocidad: $velocidad km/h"
    }
}