package com.infotep.promedio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaPromedio(modifier: Modifier = Modifier) {
    var nombre by remember { mutableStateOf("") }
    var nota1 by remember { mutableStateOf("") }
    var nota2 by remember { mutableStateOf("") }
    var nota3 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var aprobado by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Calculadora de Promedio",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del estudiante") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        CampoNota(etiqueta = "Nota 1", valor = nota1, alCambiar = { nota1 = it })
        CampoNota(etiqueta = "Nota 2", valor = nota2, alCambiar = { nota2 = it })
        CampoNota(etiqueta = "Nota 3", valor = nota3, alCambiar = { nota3 = it })

        Button(
            onClick = {
                try {
                    val estudiante = Estudiante(nombre.ifBlank { "Estudiante" })

                    val listaNotas = listOf(nota1, nota2, nota3)
                    for (texto in listaNotas) {
                        val nota = texto.toDoubleOrNull()
                            ?: throw IllegalArgumentException("Escribe las 3 notas con números")
                        estudiante.agregarNota(nota)
                    }

                    val prom = "%.1f".format(estudiante.promedio())
                    val letra = estudiante.letra()
                    resultado =
                        "${estudiante.nombre}: promedio $prom · ${estudiante.estado()} · Nota: $letra"
                    aprobado = estudiante.promedio() >= 70

                } catch (e: IllegalArgumentException) {
                    resultado = e.message ?: "Revisa los datos"
                    aprobado = false
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular promedio")
        }

        if (resultado.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (aprobado) Color(0xFFDFF5E1) else Color(0xFFFDE2E1)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = resultado,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun CampoNota(etiqueta: String, valor: String, alCambiar: (String) -> Unit) {
    OutlinedTextField(
        value = valor,
        onValueChange = alCambiar,
        label = { Text(etiqueta) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}
