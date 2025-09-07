package com.example.store.features.domain.model.cart

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class CartItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val dishId: Int,
    val quantity: Int = 1
)
