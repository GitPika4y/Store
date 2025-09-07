package com.example.store.features.domain.model.cart

import androidx.room.Embedded
import androidx.room.Relation
import com.example.store.features.domain.model.dish.Dish

data class CartWithDish (
    @Embedded val cartItem: CartItem,
    @Relation(
        parentColumn = "dishId",
        entityColumn = "id"
    )
    val dish: Dish
)