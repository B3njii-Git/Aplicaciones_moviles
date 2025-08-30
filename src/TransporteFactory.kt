// TransporteFactory.kt
class TransporteFactory {
    companion object {
        fun crearCamion(patente: String, peso: Double, capacidad: Double, distancia: Double): Result<Camion> {
            return try {
                Result.success(Camion(patente, peso, capacidad, distancia))
            } catch (e: IllegalArgumentException) {
                Result.failure(e)
            }
        }

        fun crearCamioneta(patente: String, peso: Double, capacidad: Double, urbano: Boolean): Result<Camioneta> {
            return try {
                Result.success(Camioneta(patente, peso, capacidad, urbano))
            } catch (e: IllegalArgumentException) {
                Result.failure(e)
            }
        }

        fun crearDrone(patente: String, peso: Double, capacidad: Double, velocidad: Double): Result<Drone> {
            return try {
                Result.success(Drone(patente, peso, capacidad, velocidad))
            } catch (e: IllegalArgumentException) {
                Result.failure(e)
            }
        }

        fun crearTransporteDesdeDatos(
            tipo: String,
            patente: String,
            peso: Double,
            capacidad: Double,
            parametroExtra: Double? = null,
            esUrbano: Boolean? = null
        ): Result<TransporteCarga> {
            return try {
                when (tipo.lowercase()) {
                    "camion" -> {
                        require(parametroExtra != null) { "Se requiere distancia para camión" }
                        crearCamion(patente, peso, capacidad, parametroExtra).map { it }
                    }
                    "camioneta" -> {
                        require(esUrbano != null) { "Se requiere indicar si es urbano para camioneta" }
                        crearCamioneta(patente, peso, capacidad, esUrbano).map { it }
                    }
                    "drone" -> {
                        require(parametroExtra != null) { "Se requiere velocidad para drone" }
                        crearDrone(patente, peso, capacidad, parametroExtra).map { it }
                    }
                    else -> Result.failure(IllegalArgumentException("Tipo de transporte no válido: $tipo"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}