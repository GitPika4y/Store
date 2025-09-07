package com.example.store.features.domain.use_cases.cart

import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.repository.kart.CartRepository

class DeleteItemUseCase(
    private val repository: CartRepository
) {

    suspend operator fun invoke(item: CartItem){
        repository.deleteItem(item)
    }
}
