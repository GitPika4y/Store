package com.example.store.features.domain.use_cases.dish

import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.repository.dish.DishRepository

class UpsertDishUseCase(
    private val repository: DishRepository
) {

    suspend operator fun invoke(dish: Dish){
        repository.upsertDish(dish)
    }
}
