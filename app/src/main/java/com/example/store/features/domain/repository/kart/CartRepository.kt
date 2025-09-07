package com.example.store.features.domain.repository.kart

import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.model.cart.CartWithDish
import kotlinx.coroutines.flow.Flow

interface CartRepository {

    suspend fun upsertItem(item: CartItem)

    suspend fun deleteItem(item: CartItem)

    fun getAllItems(): Flow<List<CartItem>>

    suspend fun incrementQuantity(dishId: Int)

    suspend fun decrementQuantity(dishId: Int)

    fun getCartWithDishes(): Flow<List<CartWithDish>>

    fun getCartByDishId(dishId: Int): Flow<CartItem?>
}