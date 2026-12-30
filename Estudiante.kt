package com.infotep.promedio

class Estudiante(val nombre: String) {
    private val notas = mutableListOf<Double>()

    fun agregarNota(nota: Double) {
        require(nota in 0.0..100.0) { "Cada nota debe estar entre 0 y 100" }
        notas.add(nota)
    }

    fun promedio(): Double {
        if (notas.isEmpty()) return 0.0
        return notas.average()
    }

    fun estado(): String {
        return if (promedio() >= 70) "Aprobado" else "Reprobado"
    }

    // ✅ Reto opcional
    fun letra(): String {
        return when {
            promedio() >= 90 -> "A"
            promedio() >= 80 -> "B"
            promedio() >= 70 -> "C"
            else -> "F"
        }
    }
}
