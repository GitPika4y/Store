package com.example.store.features.domain.use_cases.cart

import com.example.store.features.domain.repository.kart.CartRepository

class DecrementQuantityUseCase(
    private val repository: CartRepository
) {

    suspend operator fun  invoke(dishId: Int){
        repository.decrementQuantity(dishId)
    }
}
