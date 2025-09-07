package com.example.store.features.domain.use_cases.cart

import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.repository.kart.CartRepository
import kotlinx.coroutines.flow.Flow

class GetAllItemsUseCase(
    private val repository: CartRepository
) {

    operator fun invoke(): Flow<List<CartItem>> {
        return repository.getAllItems()
    }
}
