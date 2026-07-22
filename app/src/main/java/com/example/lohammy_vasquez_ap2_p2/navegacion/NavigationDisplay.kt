package com.example.lohammy_vasquez_ap2_p2.navegacion

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.lohammy_vasquez_ap2_p2.ui.DetailXScreen
import com.example.lohammy_vasquez_ap2_p2.ui.ListXScreen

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
        entryProvider = entryProvider {
            entry<Screen.ListX> {
                ListXScreen()
            }

            entry<Screen.DetailX> { key ->
                DetailXScreen()
            }
        }
    )
}
