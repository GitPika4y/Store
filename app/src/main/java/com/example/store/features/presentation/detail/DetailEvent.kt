package com.example.store.features.presentation.detail

sealed interface DetailEvent {

    data object AddToCart: DetailEvent
    data object IncreaseQuantity: DetailEvent
    data object DecreaseQuantity: DetailEvent

}