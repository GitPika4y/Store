package com.example.store.features.data.data_source

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.model.cart.CartWithDish
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Upsert
    suspend fun upsertItem(item: CartItem)

    @Delete
    suspend fun deleteItem(item: CartItem)

    @Query("SELECT * FROM CartItem")
    fun getAllItems(): Flow<List<CartItem>>

    @Query("UPDATE CartItem SET quantity = quantity + 1 WHERE dishId = :dishId")
    suspend fun incrementQuantity(dishId: Int)

    @Query("UPDATE CartItem SET quantity = quantity - 1 WHERE dishId = :dishId")
    suspend fun decrementQuantity(dishId: Int)

    @Transaction
    @Query("SELECT * FROM CartItem")
    fun getCartWithDishes(): Flow<List<CartWithDish>>

    @Query("SELECT * FROM CartItem WHERE dishId = :dishId LIMIT 1")
    fun getCartByDishId(dishId: Int): Flow<CartItem?>
}