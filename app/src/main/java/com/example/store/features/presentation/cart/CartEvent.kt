package com.example.store.features.presentation.cart

import com.example.store.features.domain.model.cart.CartItem

sealed interface CartEvent {

    data class IncreaseQuantity(val dishId: Int): CartEvent
    data class DecreaseQuantity(val dishId: Int): CartEvent
    data class RemoveFromCart(val cart: CartItem): CartEvent

}
