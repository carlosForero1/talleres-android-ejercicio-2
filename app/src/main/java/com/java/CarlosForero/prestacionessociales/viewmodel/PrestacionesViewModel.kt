package com.java.CarlosForero.prestacionessociales.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.java.CarlosForero.prestacionessociales.model.PrestacionesResult
import java.text.NumberFormat
import java.util.*

class PrestacionesViewModel : ViewModel() {

    var salario = mutableStateOf("")
    var diasTrabajados = mutableStateOf("")
    var tieneAuxilioTransporte = mutableStateOf(false)
    var resultado = mutableStateOf(PrestacionesResult())
    var mensajeError = mutableStateOf("")

    companion object {
        const val SALARIO_MINIMO = 1_300_000.0
        const val AUXILIO_TRANSPORTE = 162_000.0
        const val DIAS_ANIO = 360
    }

    fun calcularPrestaciones() {
        val salarioVariable = salario.value.toDoubleOrNull()
        val diasVariable = diasTrabajados.value.toIntOrNull()

        if (salarioVariable == null || salarioVariable <= 0) {
            mensajeError.value = "El salario debe ser un valor válido y mayor que 0"
            return
        }

        if (diasVariable == null || diasVariable !in 1..360) {
            mensajeError.value = "Los días trabajados deben estar entre 1 y 360"
            return
        }

        val aplicaAuxilio = salarioVariable <= (2 * SALARIO_MINIMO)
        tieneAuxilioTransporte.value = aplicaAuxilio

        val prima = (salarioVariable * diasVariable) / DIAS_ANIO
        val cesantias = if (aplicaAuxilio)
            ((salarioVariable + AUXILIO_TRANSPORTE) * diasVariable) / DIAS_ANIO
        else
            (salarioVariable * diasVariable) / DIAS_ANIO

        val interesesCesantias = (cesantias * diasVariable * 0.12) / DIAS_ANIO
        val vacaciones = (salarioVariable * diasVariable) / 720
        val total = prima + cesantias + interesesCesantias + vacaciones

        resultado.value = PrestacionesResult(prima, cesantias, interesesCesantias, vacaciones, total)
        mensajeError.value = ""
    }

    fun limpiarCampos() {
        salario.value = ""
        diasTrabajados.value = ""
        tieneAuxilioTransporte.value = false
        resultado.value = PrestacionesResult()
        mensajeError.value = ""
    }

    fun formatoCOP(valor: Double): String {
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
        return formato.format(valor)
    }
}
