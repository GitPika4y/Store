package com.example.store.features.domain.use_cases.dish

import com.example.store.features.domain.model.dish.DishWithCategory
import com.example.store.features.domain.repository.dish.DishRepository
import kotlinx.coroutines.flow.Flow

class GetDishesWithCategoriesUseCase(
    private val repository: DishRepository
) {

    operator fun invoke(): Flow<List<DishWithCategory>> {
        return repository.getDishesWithCategories()
    }
}
