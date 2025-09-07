package com.example.store.features.presentation.listing

import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishCategory

data class ListingState (
    val dishes: List<Dish> = emptyList(),
    val categories: List<DishCategory> = emptyList(),
    val selectedCategoryId: Int? = null
)