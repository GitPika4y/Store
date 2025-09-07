package com.example.store.features.data.data_source

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.domain.model.dish.DishWithCategory
import kotlinx.coroutines.flow.Flow

@Dao
interface DishDao {

    //--Categories--
    @Upsert
    suspend fun upsertCategory(category: DishCategory)

    @Query("SELECT * FROM DishCategory")
    fun getAllCategories(): Flow<List<DishCategory>>


    //--Dishes--
    @Upsert
    suspend fun upsertDish(dish: Dish)

    @Query("SELECT * FROM Dish")
    fun getAllDishes(): Flow<List<Dish>>

    @Query("SELECT * FROM Dish WHERE id = :dishId")
    suspend fun getDishById(dishId: Int): Dish?

    //-- JOIN Category + Dishes
    @Transaction
    @Query("SELECT * FROM DishCategory")
    fun getDishesWithCategories(): Flow<List<DishWithCategory>>
}