package com.example.calificaciones

fun main() {
    val analizador = AnalizadorCalificaciones()

    println("=== Análisis de Calificaciones ===")
    for (i in 1..7) {
        print("Ingresa la calificación #$i: ")
        val calificacion = readLine()?.toFloatOrNull()
        if (calificacion != null) {
            analizador.agregarCalificacion(calificacion)
        } else {
            println("Entrada inválida. Ingresa un número válido.")
            return
        }
    }

    println("\nResultados del análisis:")
    println("Promedio final: ${analizador.calcularPromedio()}")
    println("Materias aprobadas: ${analizador.contarAprobadas()}")
    println("Materias reprobadas: ${analizador.contarReprobadas()}")
    println("Calificación más alta: ${analizador.obtenerCalificacionMaxima()}")
    println("Calificación más baja: ${analizador.obtenerCalificacionMinima()}")
}