package com.example.store.features.domain.use_cases.dish

import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.domain.repository.dish.DishCategoryRepository

class UpsertCategoryUseCase(
    private val repository: DishCategoryRepository
) {

    suspend operator fun invoke(category: DishCategory){
        repository.upsertCategory(category)
    }
}
