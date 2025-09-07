package com.example.store.features.data.repository

import com.example.store.features.data.data_source.CartDao
import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.model.cart.CartWithDish
import com.example.store.features.domain.repository.kart.CartRepository
import kotlinx.coroutines.flow.Flow

class CartRepositoryImpl(
    private val dao: CartDao
): CartRepository {

    override suspend fun upsertItem(item: CartItem) {
        dao.upsertItem(item)
    }

    override suspend fun deleteItem(item: CartItem) {
        dao.deleteItem(item)
    }

    override fun getAllItems(): Flow<List<CartItem>> {
        return dao.getAllItems()
    }

    override suspend fun incrementQuantity(dishId: Int) {
        dao.incrementQuantity(dishId)
    }

    override suspend fun decrementQuantity(dishId: Int) {
        dao.decrementQuantity(dishId)
    }

    override fun getCartWithDishes(): Flow<List<CartWithDish>> {
        return dao.getCartWithDishes()
    }

    override fun getCartByDishId(dishId: Int): Flow<CartItem?> {
        return dao.getCartByDishId(dishId)
    }
}