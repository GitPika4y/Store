package com.example.store.features.data.repository

import com.example.store.features.data.data_source.DishDao
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishWithCategory
import com.example.store.features.domain.repository.dish.DishRepository
import kotlinx.coroutines.flow.Flow

class DishRepositoryImpl(
    private val dao: DishDao
): DishRepository {

    override suspend fun upsertDish(dish: Dish) {
        dao.upsertDish(dish)
    }

    override fun getAllDishes(): Flow<List<Dish>> {
        return dao.getAllDishes()
    }

    override fun getDishesWithCategories(): Flow<List<DishWithCategory>> {
        return dao.getDishesWithCategories()
    }

    override suspend fun getDishById(dishId: Int): Dish? {
        return dao.getDishById(dishId)
    }
}