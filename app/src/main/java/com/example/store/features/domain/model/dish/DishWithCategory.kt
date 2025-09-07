package com.example.store.features.domain.model.dish

import androidx.room.Embedded
import androidx.room.Relation

data class DishWithCategory(
    @Embedded val dishCategory: DishCategory,
    @Relation(
        parentColumn = "id",
        entityColumn = "categoryId"
    )
    val dishes: List<Dish>
)