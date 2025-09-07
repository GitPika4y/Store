package com.example.store.features.domain.use_cases.dish

import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.repository.dish.DishRepository
import kotlinx.coroutines.flow.Flow

class GetAllDishesUseCase(
    private val repository: DishRepository
) {

    operator fun invoke(): Flow<List<Dish>> {
        return repository.getAllDishes()
    }
}
