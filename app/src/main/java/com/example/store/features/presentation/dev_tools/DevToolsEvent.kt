package com.example.store.features.presentation.dev_tools

import com.example.store.features.domain.model.dish.DishCategory

sealed interface DevToolsEvent {

    //UseCases
    data class UpsertDish(val dishId: Int? = null): DevToolsEvent
    data object UpsertCategory: DevToolsEvent

    //State events
    data class SetCategory(val category: DishCategory): DevToolsEvent
    data class SetCategoryName(val categoryName: String): DevToolsEvent

    data class SetDishTitle(val dishTitle: String): DevToolsEvent
    data class SetDishDescription(val description: String): DevToolsEvent
    data class SetDishImageUrl(val imageUrl: String): DevToolsEvent
    data class SetDishPrice(val price: Double): DevToolsEvent

    data class ChangeAction(val action: DevToolsAction): DevToolsEvent
}
