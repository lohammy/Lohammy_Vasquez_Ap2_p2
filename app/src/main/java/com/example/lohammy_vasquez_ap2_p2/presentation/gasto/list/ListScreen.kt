package com.example.lohammy_vasquez_ap2_p2.presentation.gasto.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.lohammy_vasquez_ap2_p2.domain.model.Gasto
import com.example.lohammy_vasquez_ap2_p2.ui.theme.Lohammy_Vasquez_Ap2_p2Theme

@Composable
fun ListScreen(
    onAddGasto: () -> Unit,
    onEditGasto: (Int) -> Unit,
    viewModel: ListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    ListContent(
        uiState = uiState,
        onEvent = { event ->
            when(event) {
                is ListUiEvent.OnAddGasto -> onAddGasto()
                is ListUiEvent.OnGastoClick -> onEditGasto(event.gastoId)
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListContent(
    uiState: ListUiState,
    onEvent: (ListUiEvent) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Lista de Gastos") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { onEvent(ListUiEvent.OnAddGasto) }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Gasto")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (uiState.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (uiState.error != null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = uiState.error, color = Color.Red)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {
                    items(uiState.gastos) { gasto ->
                        GastoItem(
                            gasto = gasto,
                            onClick = { onEvent(ListUiEvent.OnGastoClick(gasto.gastoId)) }
                        )
                        HorizontalDivider()
                    }
                }

                // Summary section
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "Conteo:", fontWeight = FontWeight.Bold)
                            Text(text = "${uiState.count}")
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "Total:", fontWeight = FontWeight.Bold)
                            Text(text = "$${uiState.totalAmount}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GastoItem(
    gasto: Gasto,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "ID: ${gasto.gastoId}", fontWeight = FontWeight.Bold)
            Text(text = gasto.fecha.split("T")[0], fontSize = 12.sp, color = Color.Gray)
        }
        Text(text = "Suplidor: ${gasto.suplidor}", fontSize = 16.sp)
        Text(
            text = "Monto: $${gasto.monto}",
            modifier = Modifier.align(Alignment.End),
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ListScreenPreview() {
    Lohammy_Vasquez_Ap2_p2Theme {
        ListContent(
            uiState = ListUiState(
                gastos = listOf(
                    Gasto(1, "2026-07-22T00:00:00", "Suplidor A", "123", 18.0, 100.0),
                    Gasto(2, "2026-07-22T00:00:00", "Suplidor B", "456", 36.0, 200.0)
                ),
                count = 2,
                totalAmount = 300.0
            ),
            onEvent = {}
        )
    }
}
