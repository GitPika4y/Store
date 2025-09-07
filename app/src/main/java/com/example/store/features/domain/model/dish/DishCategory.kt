package com.example.store.features.domain.model.dish

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class DishCategory(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val categoryName: String
)
