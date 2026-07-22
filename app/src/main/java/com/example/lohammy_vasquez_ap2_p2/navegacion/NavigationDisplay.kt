package com.example.lohammy_vasquez_ap2_p2.navegacion

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.lohammy_vasquez_ap2_p2.presentation.gasto.edit.EditScreen
import com.example.lohammy_vasquez_ap2_p2.presentation.gasto.list.ListScreen

@Composable
fun NavigationDisplay (
    backStack: NavBackStack<Screen>,
    innerPadding: PaddingValues
){
    NavDisplay(
        backStack = backStack,
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Screen.GastoList> {
                ListScreen(
                    onAddGasto = { backStack.add(Screen.GastoEdit(0)) },
                    onEditGasto = { id -> backStack.add(Screen.GastoEdit(id)) }
                )
            }

            entry<Screen.GastoEdit> { key ->
                EditScreen(
                    gastoId = key.gastoId,
                    onNavigateBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
