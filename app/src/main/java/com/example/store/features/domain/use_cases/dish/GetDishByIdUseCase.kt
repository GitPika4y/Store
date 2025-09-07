package com.example.store.features.domain.use_cases.dish

import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.repository.dish.DishRepository

class GetDishByIdUseCase(
    private val repository: DishRepository
) {

    suspend operator fun invoke(dishId: Int): Dish? {
        return repository.getDishById(dishId)
    }
}
