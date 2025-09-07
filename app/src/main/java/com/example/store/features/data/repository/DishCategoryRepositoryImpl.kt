package com.example.store.features.data.repository

import com.example.store.features.data.data_source.DishDao
import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.domain.repository.dish.DishCategoryRepository
import kotlinx.coroutines.flow.Flow

class DishCategoryRepositoryImpl(
    private val dao: DishDao
): DishCategoryRepository {

    override suspend fun upsertCategory(category: DishCategory) {
        dao.upsertCategory(category)
    }

    override fun getAllCategories(): Flow<List<DishCategory>> {
        return dao.getAllCategories()
    }
}