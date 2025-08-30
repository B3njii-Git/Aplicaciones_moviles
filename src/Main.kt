// Main.kt
fun main() {
    println("=== SISTEMA DE REGISTRO DE TRANSPORTE DE CARGA ===\n")

    val transportes = mutableListOf<TransporteCarga>()
    val factory = TransporteFactory

    // Registrar vehículos
    registrarVehiculos(transportes, factory)

    // Mostrar información
    mostrarInformacionTransportes(transportes)

    // Demostrar polimorfismo
    demostrarPolimorfismo(transportes)
}

fun registrarVehiculos(transportes: MutableList<TransporteCarga>, factory: TransporteFactory.Companion) {
    println("1. Registrando camión:")
    val resultadoCamion = factory.crearCamion(
        patente = "ABC123",
        peso = 5000.0,
        capacidad = 10000.0,
        distancia = 250.0
    )

    manejarResultado(resultadoCamion, transportes, "camión")

    println("\n2. Registrando camioneta:")
    val resultadoCamioneta = factory.crearCamioneta(
        patente = "XYZ789",
        peso = 1500.0,
        capacidad = 2000.0,
        urbano = true
    )

    manejarResultado(resultadoCamioneta, transportes, "camioneta")

    println("\n3. Intentando registrar drone con error:")
    val resultadoDroneError = factory.crearDrone(
        patente = "",  // Error intencional
        peso = 5.0,
        capacidad = 10.0,
        velocidad = 80.0
    )

    manejarResultado(resultadoDroneError, transportes, "drone")

    println("\n4. Registrando drone correctamente:")
    val resultadoDrone = factory.crearDrone(
        patente = "DRN001",
        peso = 8.0,
        capacidad = 15.0,
        velocidad = 60.0
    )

    manejarResultado(resultadoDrone, transportes, "drone")
}

fun manejarResultado(
    resultado: Result<out TransporteCarga>,
    transportes: MutableList<TransporteCarga>,
    tipo: String
) {
    when {
        resultado.isSuccess -> {
            transportes.add(resultado.getOrThrow())
            println("✅ ${tipo.replaceFirstChar { it.uppercase() }} registrado exitosamente")
        }
        resultado.isFailure -> {
            println("❌ Error al registrar $tipo: ${resultado.exceptionOrNull()?.message}")
        }
    }
}

fun mostrarInformacionTransportes(transportes: List<TransporteCarga>) {
    println("\n=== INFORMACIÓN DE TRANSPORTES REGISTRADOS ===")
    if (transportes.isEmpty()) {
        println("No hay transportes registrados.")
    } else {
        transportes.forEachIndexed { index, transporte ->
            println("${index + 1}. ${transporte.mostrarInformacion()}")
        }
    }
}

fun demostrarPolimorfismo(transportes: List<TransporteCarga>) {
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