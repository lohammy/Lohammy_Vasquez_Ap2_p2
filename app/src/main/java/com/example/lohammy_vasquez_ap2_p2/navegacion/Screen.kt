package com.example.lohammy_vasquez_ap2_p2.navegacion

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class Screen: NavKey {

    @Serializable
    object ListX: Screen()

    @Serializable
    data class DetailX(val id: Int): Screen()
}