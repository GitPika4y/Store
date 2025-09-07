package com.example.store.features.presentation.listing

import com.example.store.features.domain.model.dish.DishCategory

sealed interface ListingEvent {

    data class SetCategoryFilter(val categoryId: Int?): ListingEvent
}