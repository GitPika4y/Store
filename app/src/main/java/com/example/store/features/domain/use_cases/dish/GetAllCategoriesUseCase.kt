package com.example.store.features.domain.use_cases.dish

import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.domain.repository.dish.DishCategoryRepository
import kotlinx.coroutines.flow.Flow

class GetAllCategoriesUseCase(
    private val repository: DishCategoryRepository
) {

    operator fun invoke(): Flow<List<DishCategory>> {
        return repository.getAllCategories()
    }
}
