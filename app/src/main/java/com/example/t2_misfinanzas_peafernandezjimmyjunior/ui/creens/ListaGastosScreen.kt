package com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.creens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.components.GastoItem
import com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.viewmodel.FinanzasViewModel
import androidx.compose.runtime.getValue
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.ui.Alignment
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.model.Gasto


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaGastosScreen(navController: NavController, viewModel: FinanzasViewModel) {
    val gastos by viewModel.gastos.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Finanzas 💸") },
                actions = {
                    IconButton(onClick = { navController.navigate("registrar") }) {
                        Icon(Icons.Default.Add, contentDescription = "Agregar Gasto")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(gastos) { gasto ->
                    GastoItem(gasto, onDelete = { viewModel.eliminar(gasto.id) })
                }
            }

            val total = gastos.sumOf { it.monto }
            Text(
                text = "Total: -$${"%.2f".format(total)}",
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
fun GastoItem(gasto: Gasto, onDelete: () -> Unit) {
    Card (modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Row (
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "${gasto.icono} ${gasto.categoriaNombre}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    gasto.fecha,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("-$${"%.2f".format(gasto.monto)}")
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                }
            }
        }
    }
}
