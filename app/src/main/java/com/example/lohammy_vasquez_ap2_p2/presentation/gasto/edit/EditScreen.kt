package com.example.lohammy_vasquez_ap2_p2.presentation.gasto.edit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    gastoId: Int,
    onNavigateBack: () -> Unit,
    viewModel: EditViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(gastoId) {
        viewModel.loadGasto(gastoId)
    }

    LaunchedEffect(uiState.success) {
        if (uiState.success) {
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (gastoId == 0) "Nuevo Gasto" else "Editar Gasto") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atras")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.suplidor,
                onValueChange = { viewModel.onEvent(EditUiEvent.SuplidorChanged(it)) },
                label = { Text("Suplidor") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.errorSuplidor != null,
                supportingText = { uiState.errorSuplidor?.let { Text(it) } }
            )

            OutlinedTextField(
                value = uiState.ncf,
                onValueChange = { viewModel.onEvent(EditUiEvent.NcfChanged(it)) },
                label = { Text("NCF") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = if (uiState.itbis == 0.0) "" else uiState.itbis.toString(),
                onValueChange = { viewModel.onEvent(EditUiEvent.ItbisChanged(it)) },
                label = { Text("ITBIS") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            OutlinedTextField(
                value = if (uiState.monto == 0.0) "" else uiState.monto.toString(),
                onValueChange = { viewModel.onEvent(EditUiEvent.MontoChanged(it)) },
                label = { Text("Monto") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.errorMonto != null,
                supportingText = { uiState.errorMonto?.let { Text(it) } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { viewModel.onEvent(EditUiEvent.SaveGasto) },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                } else {
                    Text("Guardar")
                }
            }

            uiState.errorMessage?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
