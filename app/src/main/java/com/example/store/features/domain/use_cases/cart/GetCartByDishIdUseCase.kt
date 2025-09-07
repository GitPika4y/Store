package com.example.store.features.domain.use_cases.cart

import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.repository.dish.DishRepository
import com.example.store.features.domain.repository.kart.CartRepository
import kotlinx.coroutines.flow.Flow

class GetCartByDishIdUseCase(
    private val repository: CartRepository
) {

    operator fun invoke(dishId:Int): Flow<CartItem?> {
        return repository.getCartByDishId(dishId)
    }
}
