package com.example.store.features.domain.repository.dish

import com.example.store.features.domain.model.dish.DishCategory
import kotlinx.coroutines.flow.Flow

interface DishCategoryRepository {

    suspend fun upsertCategory(category: DishCategory)

    fun getAllCategories(): Flow<List<DishCategory>>
}