package com.ucaldas.prestaciones_hoyosesteban.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ucaldas.prestaciones_hoyosesteban.viewmodel.PrestacionesViewModel
import java.text.NumberFormat
import java.util.Locale





private fun Double.toCOP(): String {
    val format = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
    return format.format(this)
}

@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel = viewModel()) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "CALCULADORA DE PRESTACIONES SOCIALES",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 24.dp)
        )


        OutlinedTextField(
            value = viewModel.salario,
            onValueChange = { viewModel.updateSalario(it.filter { it.isDigit() }) },
            label = { Text("Salario Mensual (\$)", style = MaterialTheme.typography.bodyLarge) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            placeholder = { Text("Ingrese salario") }
        )


        OutlinedTextField(
            value = viewModel.diasTrabajados,
            onValueChange = { viewModel.updateDiasTrabajados(it.filter { it.isDigit() }) },
            label = { Text("Días Trabajados (máx 360)", style = MaterialTheme.typography.bodyLarge) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            placeholder = { Text("Ingrese días") }
        )


        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = viewModel.tieneAuxilioTransporte,
                onCheckedChange = { viewModel.toggleAuxilioTransporte(it) }
            )
            Text(text = "Incluir Auxilio de Transporte (Si Aplica)", modifier = Modifier.padding(start = 8.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { viewModel.calcularPrestaciones() }) {
                Text("CALCULAR")
            }
            Button(onClick = { viewModel.limpiarCampos() }) {
                Text("LIMPIAR")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))


        if (viewModel.resultado.total > 0.0) {
            Text("RESULTADOS", style = MaterialTheme.typography.titleLarge)

            Spacer(modifier = Modifier.height(8.dp))

            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {

                ResultRow(label = "Prima de Servicios:", value = viewModel.resultado.prima.toCOP())
                ResultRow(label = "Cesantías:", value = viewModel.resultado.cesantias.toCOP())
                ResultRow(label = "Intereses s/Cesantías:", value = viewModel.resultado.interesesCesantias.toCOP())
                ResultRow(label = "Vacaciones:", value = viewModel.resultado.vacaciones.toCOP())
            }

            Spacer(modifier = Modifier.height(16.dp))


            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer) // Color destacado
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("TOTAL PRESTACIONES:", fontWeight = FontWeight.ExtraBold)
                    Text(viewModel.resultado.total.toCOP(), fontWeight = FontWeight.ExtraBold)
                }
            }
        }


        if (viewModel.mostrarError) {
            AlertDialog(
                onDismissRequest = { viewModel.mostrarError = false },
                title = { Text("Error de Validación") },
                text = { Text(viewModel.mensajeError) },
                confirmButton = {
                    Button(onClick = { viewModel.mostrarError = false }) {
                        Text("Aceptar")
                    }
                }
            )
        }
    }
}


@Composable
fun ResultRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Text(value, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyLarge)
    }
}