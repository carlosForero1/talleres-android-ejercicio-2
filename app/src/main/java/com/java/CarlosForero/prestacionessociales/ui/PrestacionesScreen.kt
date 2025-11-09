package com.java.CarlosForero.prestacionessociales.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.java.CarlosForero.prestacionessociales.viewmodel.PrestacionesViewModel

@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel = viewModel()) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("CALCULADORA DE PRESTACIONES SOCIALES", style = MaterialTheme.typography.h6)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.salario.value,
            onValueChange = { viewModel.salario.value = it },
            label = { Text("Salario mensual ($)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = viewModel.diasTrabajados.value,
            onValueChange = { viewModel.diasTrabajados.value = it },
            label = { Text("Días trabajados (máx 360)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = viewModel.tieneAuxilioTransporte.value,
                onCheckedChange = { viewModel.tieneAuxilioTransporte.value = it }
            )
            Text("Recibe auxilio de transporte")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { viewModel.calcularPrestaciones() }) {
                Text("Calcular")
            }
            Button(onClick = { viewModel.limpiarCampos() }) {
                Text("Limpiar")
            }
        }

        if (viewModel.mensajeError.value.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = viewModel.mensajeError.value,
                color = Color.Red
            )
        }

        val resultado = viewModel.resultado.value
        if (resultado.total > 0) {
            Spacer(modifier = Modifier.height(16.dp))
            Divider(color = Color.Gray)
            Text("RESULTADOS", style = MaterialTheme.typography.subtitle1)

            Text("Prima de Servicios: ${viewModel.formatoCOP(resultado.prima)}")
            Text("Cesantías: ${viewModel.formatoCOP(resultado.cesantias)}")
            Text("Intereses s/Cesantías: ${viewModel.formatoCOP(resultado.interesesCesantias)}")
            Text("Vacaciones: ${viewModel.formatoCOP(resultado.vacaciones)}")

            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE0F7FA))
                    .padding(12.dp)
            ) {
                Text("TOTAL PRESTACIONES: ${viewModel.formatoCOP(resultado.total)}")
            }
        }
    }
}
