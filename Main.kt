fun main() {

    val notas = listOf(5.5, 3.8, 6.0, 4.0, 2.9)

    println("Lista completa de notas:")
    for (nota in notas) {
        println(nota)
    }

    val aprobadas = notas.filter { it >= 4.0 }

    println("Notas aprobadas:")
    println(aprobadas)

    val promedio = notas.average()

    println("Promedio de notas:")
    println(promedio)

    val resultado = estaAprobado(5.5)

    println("¿La nota 5.5 está aprobada?")
    println(resultado)
}

fun estaAprobado(nota: Double): Boolean {
    return nota >= 4.0
}