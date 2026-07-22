package com.example.lohammy_vasquez_ap2_p2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import com.example.lohammy_vasquez_ap2_p2.navegacion.NavigationDisplay
import com.example.lohammy_vasquez_ap2_p2.navegacion.Screen
import com.example.lohammy_vasquez_ap2_p2.ui.theme.Lohammy_Vasquez_Ap2_p2Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lohammy_Vasquez_Ap2_p2Theme {
                val backStack = remember { NavBackStack<Screen>(Screen.GastoList) }
                
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavigationDisplay(
                        backStack = backStack,
                        innerPadding = innerPadding
                    )
                }
            }
        }
    }
}
