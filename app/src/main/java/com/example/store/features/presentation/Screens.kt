package com.example.store.features.presentation

import androidx.annotation.StyleRes
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screens {

    @Serializable
    data object DevTools: Screens

    @Serializable
    data object Listing: Screens

    @Serializable
    data object Cart: Screens

    @Serializable
    data class Detail(val dishId: Int): Screens
}