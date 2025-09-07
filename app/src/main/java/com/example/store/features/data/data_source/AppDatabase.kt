package com.example.store.features.data.data_source

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishCategory

@Database(
    entities = [
        Dish::class,
        DishCategory::class,
        CartItem::class
               ],
    version = 1
)
abstract class StoreDatabase: RoomDatabase() {

    abstract val dishDao: DishDao
    abstract val cartDao: CartDao

    companion object {
        const val DB_NAME = "store_db"
    }
}