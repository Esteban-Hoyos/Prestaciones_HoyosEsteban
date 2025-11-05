package com.ucaldas.prestaciones_hoyosesteban.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ucaldas.prestaciones_hoyosesteban.model.PrestacionesResult

class PrestacionesViewModel : ViewModel() {


    companion object {
        const val SMLMV = 1_300_000.0
        const val AUXILIO_TRANSPORTE = 162_000.0
        const val DIAS_ANIO = 360.0
        const val INTERES_CESANTIAS_RATE = 0.12
    }



    var salario by mutableStateOf("")
        private set

    var diasTrabajados by mutableStateOf("")
        private set

    var tieneAuxilioTransporte by mutableStateOf(false)
        private set

    var resultado by mutableStateOf(PrestacionesResult())
        private set

    var mostrarError by mutableStateOf(false)


    var mensajeError by mutableStateOf("")




    fun updateSalario(nuevoSalario: String) {
        salario = nuevoSalario
        mostrarError = false
    }

    fun updateDiasTrabajados(nuevosDias: String) {
        diasTrabajados = nuevosDias
        mostrarError = false
    }

    fun toggleAuxilioTransporte(isChecked: Boolean) {
        tieneAuxilioTransporte = isChecked
    }

    fun limpiarCampos() {
        salario = ""
        diasTrabajados = ""
        tieneAuxilioTransporte = false
        resultado = PrestacionesResult()
        mostrarError = false
        mensajeError = ""
    }

    fun calcularPrestaciones() {
        val salarioD = salario.toDoubleOrNull()
        val diasD = diasTrabajados.toDoubleOrNull()

        if (salarioD == null || diasD == null) {
            mensajeError = "Por favor, ingresa el Salario y los Días trabajados."
            mostrarError = true
            resultado = PrestacionesResult()
            return
        }


        if (salarioD <= 0) {
            mensajeError = "El salario debe ser mayor a cero."
            mostrarError = true
            resultado = PrestacionesResult()
            return
        }


        if (diasD < 1 || diasD > DIAS_ANIO) {
            mensajeError = "Los días trabajados deben estar entre 1 y 360."
            mostrarError = true
            resultado = PrestacionesResult()
            return
        }


        mostrarError = false
        mensajeError = ""


        val limiteAuxilio = 2 * SMLMV
        val aplicaAuxilio = tieneAuxilioTransporte && (salarioD <= limiteAuxilio)


        val salarioIntegral = if (aplicaAuxilio) {
            salarioD + AUXILIO_TRANSPORTE
        } else {
            salarioD
        }



        val primaCalculada = (salarioD * diasD) / DIAS_ANIO


        val cesantiasCalculadas = (salarioIntegral * diasD) / DIAS_ANIO


        val vacacionesCalculadas = (salarioD * diasD) / (DIAS_ANIO * 2)


        val interesesCesantiasCalculados =
            (cesantiasCalculadas * diasD * INTERES_CESANTIAS_RATE) / DIAS_ANIO

        val totalCalculado = primaCalculada + cesantiasCalculadas + interesesCesantiasCalculados + vacacionesCalculadas


        resultado = PrestacionesResult(
            prima = primaCalculada,
            cesantias = cesantiasCalculadas,
            interesesCesantias = interesesCesantiasCalculados,
            vacaciones = vacacionesCalculadas,
            total = totalCalculado
        )
    }
}