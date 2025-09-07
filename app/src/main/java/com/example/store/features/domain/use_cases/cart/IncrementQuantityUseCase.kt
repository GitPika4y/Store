package com.example.store.features.domain.use_cases.cart

import com.example.store.features.domain.repository.kart.CartRepository

class IncrementQuantityUseCase(
    private val repository: CartRepository
) {

    suspend operator fun invoke(dishId: Int){
        repository.incrementQuantity(dishId)
    }
}
