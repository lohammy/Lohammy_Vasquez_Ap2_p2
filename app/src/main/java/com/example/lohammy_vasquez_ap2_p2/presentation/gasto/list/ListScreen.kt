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
import java.util.Locale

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
            TopAppBar(
                title = { Text("Registro de Gastos", style = MaterialTheme.typography.titleLarge) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onEvent(ListUiEvent.OnAddGasto) },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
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
                    Text(text = uiState.error, color = MaterialTheme.colorScheme.error)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(uiState.gastos) { gasto ->
                        GastoItem(
                            gasto = gasto,
                            onClick = { onEvent(ListUiEvent.OnGastoClick(gasto.gastoId)) }
                        )
                    }
                }

                // Simplified Summary
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    tonalElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "Gastos: ${uiState.count}", style = MaterialTheme.typography.bodyMedium)
                        }
                        Text(
                            text = "Total: $${String.format(Locale.getDefault(), "%.2f", uiState.totalAmount)}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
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
    ListItem(
        modifier = Modifier.clickable(onClick = onClick),
        headlineContent = { Text(gasto.suplidor, fontWeight = FontWeight.SemiBold) },
        supportingContent = { Text("NCF: ${gasto.ncf ?: "N/A"}") },
        overlineContent = { Text(gasto.fecha.take(10), fontSize = 11.sp) },
        trailingContent = {
            Text(
                text = "$${gasto.monto}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    )
    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp)
}

@Preview(showBackground = true)
@Composable
fun ListScreenPreview() {
    Lohammy_Vasquez_Ap2_p2Theme {
        ListContent(
            uiState = ListUiState(
                gastos = listOf(
                    Gasto(1, "2026-07-22", "Suplidor Ejemplo", "B0100000001", 18.0, 1500.0),
                    Gasto(2, "2026-07-23", "Otro Suplidor", null, 0.0, 500.0)
                ),
                count = 2,
                totalAmount = 2000.0
            ),
            onEvent = {}
        )
    }
}
