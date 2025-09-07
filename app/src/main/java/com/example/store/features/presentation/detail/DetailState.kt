package com.example.store.features.presentation.detail

import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.model.dish.Dish

data class DetailState (
    val currentDish: Dish? = null,
    val cartItem: CartItem? = null
){
    val canDecrease: Boolean
        get() = cartItem?.quantity?.let { it > 1 } ?: false
}