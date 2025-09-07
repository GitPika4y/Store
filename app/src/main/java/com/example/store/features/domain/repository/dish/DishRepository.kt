package com.example.store.features.domain.repository.dish

import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishWithCategory
import kotlinx.coroutines.flow.Flow

interface DishRepository {

    suspend fun upsertDish(dish: Dish)

    fun getAllDishes(): Flow<List<Dish>>

    fun getDishesWithCategories(): Flow<List<DishWithCategory>>

    suspend fun getDishById(dishId: Int): Dish?
}