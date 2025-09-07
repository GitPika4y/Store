package com.example.store.features.domain.use_cases.cart

import com.example.store.features.domain.model.cart.CartWithDish
import com.example.store.features.domain.repository.kart.CartRepository
import kotlinx.coroutines.flow.Flow

class GetCartWithDishesUseCase(
    private val repository: CartRepository
) {

    operator fun invoke(): Flow<List<CartWithDish>> {
        return repository.getCartWithDishes()
    }
}
