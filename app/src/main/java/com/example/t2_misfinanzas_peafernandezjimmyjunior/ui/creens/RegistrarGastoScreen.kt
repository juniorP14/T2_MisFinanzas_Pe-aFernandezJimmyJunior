package com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.creens

import android.app.Activity
import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.model.Categoria
import com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.viewmodel.FinanzasViewModel
import java.text.SimpleDateFormat
import java.util.*


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrarGastoScreen(navController: NavController, viewModel: FinanzasViewModel) {
    val context = LocalContext.current
    val activity = remember(context) { context as? Activity }

    var monto by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }

    val categorias = viewModel.obtenerCategorias()
    var categoriaSeleccionada by remember { mutableStateOf<Categoria?>(null) }
    var expanded by remember { mutableStateOf(false) }

    // 🔹 Fecha inicial
    val calendar = remember { Calendar.getInstance() }
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }

    if (fecha.isEmpty()) {
        fecha = dateFormat.format(calendar.time)
    }

    // 🔹 Crear el DatePickerDialog con un contexto de Activity válido
    val datePickerDialog = remember(activity) {
        activity?.let {
            DatePickerDialog(
                it,
                { _, year, month, dayOfMonth ->
                    fecha = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Registrar Gasto") }) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 🔹 Campo de monto
            OutlinedTextField(
                value = monto,
                onValueChange = { monto = it },
                label = { Text("Monto") },
                modifier = Modifier.fillMaxWidth()
            )

            // 🔹 Campo de descripción
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción (opcional)") },
                modifier = Modifier.fillMaxWidth()
            )

            // 🔹 Campo de fecha (abre el selector al tocarlo)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { datePickerDialog?.show() } // abre el selector al tocarlo
            ) {
                OutlinedTextField(
                    value = fecha,
                    onValueChange = {},
                    label = { Text("Fecha") },
                    readOnly = true,
                    enabled = false, // mantiene el estilo pero evita edición manual
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledTextColor = MaterialTheme.colorScheme.onSurface,
                        disabledBorderColor = MaterialTheme.colorScheme.outline,
                        disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }

            // 🔹 Menú desplegable de categorías
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    readOnly = true,
                    value = categoriaSeleccionada?.let { "${it.icono} ${it.nombre}" }
                        ?: "Seleccionar categoría",
                    onValueChange = {},
                    label = { Text("Categoría") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    categorias.forEach { categoria ->
                        DropdownMenuItem(
                            text = { Text("${categoria.icono} ${categoria.nombre}") },
                            onClick = {
                                categoriaSeleccionada = categoria
                                expanded = false
                            }
                        )
                    }
                }
            }

            // 🔹 Botón para guardar
            Button(
                onClick = {
                    val montoDouble = monto.toDoubleOrNull() ?: return@Button
                    val categoriaId = categoriaSeleccionada?.id ?: return@Button

                    viewModel.agregarGasto(
                        monto = montoDouble,
                        descripcion = descripcion,
                        fecha = fecha,
                        categoriaId = categoriaId
                    )
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = categoriaSeleccionada != null
            ) {
                Text("Guardar Gasto")
            }
        }
    }
}

