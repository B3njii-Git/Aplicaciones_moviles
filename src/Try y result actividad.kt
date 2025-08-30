import kotlin.IllegalArgumentException

// Clase abstracta base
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

// Clase Camion
class Camion(patente: String, peso: Double, capacidad: Double, val distancia: Double)
    : TransporteCarga(patente, peso, capacidad) {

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

// Clase Camioneta
class Camioneta(patente: String, peso: Double, capacidad: Double, val urbano: Boolean)
    : TransporteCarga(patente, peso, capacidad) {

    override fun calcularCostoEnvio(): Double {
        val costoBase = peso * 0.8 + 50
        return if (urbano) costoBase * 1.2 else costoBase
    }

    override fun mostrarInformacion(): String {
        val zona = if (urbano) "Urbano" else "Interurbano"
        return "Camioneta - " + super.mostrarInformacion() + ", Zona: $zona"
    }
}

// Clase Drone
class Drone(patente: String, peso: Double, capacidad: Double, val velocidad: Double)
    : TransporteCarga(patente, peso, capacidad) {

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

// Función para crear transporte con manejo de errores usando Result
fun crearTransporte(
    tipo: String,
    patente: String,
    peso: Double,
    capacidad: Double,
    parametroExtra: Double? = null,
    esUrbano: Boolean? = null
): Result<TransporteCarga> {
    return try {
        val transporte = when (tipo.lowercase()) {
            "camion" -> {
                require(parametroExtra != null) { "Se requiere distancia para camión" }
                Camion(patente, peso, capacidad, parametroExtra)
            }
            "camioneta" -> {
                require(esUrbano != null) { "Se requiere indicar si es urbano para camioneta" }
                Camioneta(patente, peso, capacidad, esUrbano)
            }
            "drone" -> {
                require(parametroExtra != null) { "Se requiere velocidad para drone" }
                Drone(patente, peso, capacidad, parametroExtra)
            }
            else -> throw IllegalArgumentException("Tipo de transporte no válido: $tipo")
        }
        Result.success(transporte)
    } catch (e: IllegalArgumentException) {
        Result.failure(e)
    } catch (e: Exception) {
        Result.failure(RuntimeException("Error al crear el transporte: ${e.message}"))
    }
}

// Función principal
fun main() {
    println("=== SISTEMA DE REGISTRO DE TRANSPORTE DE CARGA ===\n")

    // Registrar vehículos
    val transportes = mutableListOf<TransporteCarga>()

    // Intentar registrar primer vehículo (Camión)
    println("1. Registrando camión:")
    val resultadoCamion = crearTransporte(
        tipo = "camion",
        patente = "ABC123",
        peso = 5000.0,
        capacidad = 10000.0,
        parametroExtra = 250.0
    )

    when {
        resultadoCamion.isSuccess -> {
            transportes.add(resultadoCamion.getOrThrow())
            println("✅ Camión registrado exitosamente")
        }
        resultadoCamion.isFailure -> {
            println("❌ Error al registrar camión: ${resultadoCamion.exceptionOrNull()?.message}")
        }
    }
    println()

    // Intentar registrar segundo vehículo (Camioneta)
    println("2. Registrando camioneta:")
    val resultadoCamioneta = crearTransporte(
        tipo = "camioneta",
        patente = "XYZ789",
        peso = 1500.0,
        capacidad = 2000.0,
        esUrbano = true
    )

    when {
        resultadoCamioneta.isSuccess -> {
            transportes.add(resultadoCamioneta.getOrThrow())
            println("✅ Camioneta registrada exitosamente")
        }
        resultadoCamioneta.isFailure -> {
            println("❌ Error al registrar camioneta: ${resultadoCamioneta.exceptionOrNull()?.message}")
        }
    }
    println()

    // Intentar registrar tercer vehículo (Drone) con error intencional
    println("3. Intentando registrar drone con error:")
    val resultadoDroneError = crearTransporte(
        tipo = "drone",
        patente = "",  // Patente vacía - debería fallar
        peso = 5.0,
        capacidad = 10.0,
        parametroExtra = 80.0
    )

    when {
        resultadoDroneError.isSuccess -> {
            transportes.add(resultadoDroneError.getOrThrow())
            println("✅ Drone registrado exitosamente")
        }
        resultadoDroneError.isFailure -> {
            println("❌ Error al registrar drone: ${resultadoDroneError.exceptionOrNull()?.message}")
        }
    }
    println()

    // Registrar drone correctamente
    println("4. Registrando drone correctamente:")
    val resultadoDrone = crearTransporte(
        tipo = "drone",
        patente = "DRN001",
        peso = 8.0,
        capacidad = 15.0,
        parametroExtra = 60.0
    )

    when {
        resultadoDrone.isSuccess -> {
            transportes.add(resultadoDrone.getOrThrow())
            println("✅ Drone registrado exitosamente")
        }
        resultadoDrone.isFailure -> {
            println("❌ Error al registrar drone: ${resultadoDrone.exceptionOrNull()?.message}")
        }
    }
    println()

    // Mostrar información de todos los transportes registrados
    println("=== INFORMACIÓN DE TRANSPORTES REGISTRADOS ===")
    if (transportes.isEmpty()) {
        println("No hay transportes registrados.")
    } else {
        transportes.forEachIndexed { index, transporte ->
            println("${index + 1}. ${transporte.mostrarInformacion()}")
        }
    }

    // Demostrar polimorfismo
    println("\n=== DEMOSTRACIÓN DE POLIMORFISMO ===")
    transportes.forEach { transporte ->
        try {
            val costo = transporte.calcularCostoEnvio()
            println("${transporte::class.simpleName}: Costo calculado = $${"%.2f".format(costo)}")
        } catch (e: Exception) {
            println("${transporte::class.simpleName}: Error al calcular costo - ${e.message}")
        }
    }
}

// Función de prueba adicional para mostrar el uso de try-catch
fun pruebaCalculoCosto() {
    println("\n=== PRUEBA DE CÁLCULO CON ERRORES ===")

    try {
        // Esto debería fallar por exceso de peso
        val camionError = Camion("ERROR01", 15000.0, 10000.0, 100.0)
        val costo = camionError.calcularCostoEnvio()
        println("Costo calculado: $${"%.2f".format(costo)}")
    } catch (e: Exception) {
        println("Error controlado: ${e.message}")
    }
}