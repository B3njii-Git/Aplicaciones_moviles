// TransporteCarga.kt
abstract class TransporteCarga(
    val patente: String,
    val peso: Double,
    val capacidad: Double
) {
    init {
        require(patente.isNotBlank()) { "La patente no puede estar vacía" }
        require(peso > 0) { "El peso debe ser mayor a 0" }
        require(capacidad > 0) { "La capacidad debe ser mayor a 0" }
        require(peso <= capacidad) { "El peso no puede exceder la capacidad" }
    }

    abstract fun calcularCostoEnvio(): Double

    open fun mostrarInformacion(): String {
        return "Patente: $patente, Peso: $peso kg, Capacidad: $capacidad kg, " +
                "Costo: $${"%.2f".format(calcularCostoEnvio())}"
    }
}