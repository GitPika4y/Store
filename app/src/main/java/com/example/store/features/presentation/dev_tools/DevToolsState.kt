package com.example.store.features.presentation.dev_tools

import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.domain.model.dish.DishWithCategory
import kotlinx.coroutines.flow.StateFlow

data class DevToolsState(
    val dishes: List<DishWithCategory> = emptyList(),

    val dishTitle: String = "",
    val dishDescription: String = "",
    val dishPrice: Double = 0.0,
    val dishImageUrl: String = "",
    val dishCategoryId: Int = 0,

    val category: DishCategory = DishCategory(
        id = 0,
        categoryName = ""
    ),
    val categoryName: String = "",

    val selectedAction: DevToolsAction = DevToolsAction.DISHES_LIST,
    val categories: List<DishCategory> = emptyList()
){
    val actions: List<DevToolsAction> get() = DevToolsAction.entries
}
