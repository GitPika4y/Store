package com.example.store.features.presentation.cart

import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.model.cart.CartWithDish

data class CartState (
    val cartItems: List<CartWithDish> = emptyList()
)