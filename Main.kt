fun main() {

    // Lista de notas
    val notas = listOf(5.5, 3.8, 6.0, 4.0, 2.9)

    // Mostrar todas las notas
    println("Lista completa de notas:")
    for (nota in notas) {
        println(nota)
    }

    // Obtener notas aprobadas
    val aprobadas = notas.filter { it >= 4.0 }

    println("Notas aprobadas:")
    println(aprobadas)

    // Calcular promedio
    val promedio = notas.average()

    println("Promedio de notas:")
    println(promedio)

    // Usar la función
    val resultado = estaAprobado(5.5)

    println("¿La nota 5.5 está aprobada?")
    println(resultado)
}

// Esta función debe aparecer SOLO UNA VEZ
fun estaAprobado(nota: Double): Boolean {
    return nota >= 4.0
}