package com.example.store.features.presentation.dev_tools

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.domain.model.dish.DishWithCategory
import com.example.store.features.domain.use_cases.dish.DishUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DevToolsViewModel @Inject constructor(
    private val dishUseCases: DishUseCases
): ViewModel() {

    private val _state = MutableStateFlow(DevToolsState())
    val state: StateFlow<DevToolsState> = _state

    private val _uiEvent = MutableSharedFlow<UIEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    init {
        viewModelScope.launch {
            combine(
                dishUseCases.getAllCategories(),
                dishUseCases.getDishesWithCategories()
            ){ categories, dishes -> categories to dishes
            }.collect{ (categories, dishes) ->
                _state.update { it.copy(
                    categories = categories,
                    dishes = dishes
                ) }
            }
        }
    }

    fun onEvent(event: DevToolsEvent){
        when(event){
            is DevToolsEvent.SetDishDescription -> {
                _state.update { it.copy(
                    dishDescription = event.description
                ) }
            }
            is DevToolsEvent.SetDishImageUrl -> {
                _state.update { it.copy(
                    dishImageUrl = event.imageUrl
                ) }
            }
            is DevToolsEvent.SetDishTitle -> {
                _state.update { it.copy(
                    dishTitle = event.dishTitle
                ) }
            }
            is DevToolsEvent.SetDishPrice -> {
                _state.update { it.copy(
                    dishPrice = event.price
                ) }
            }
            is DevToolsEvent.UpsertDish -> {
                //TODO check blank fields

                val dishId = event.dishId ?: 0
                viewModelScope.launch {
                    dishUseCases.upsertDish(
                        dish = Dish(
                            id = dishId,
                            categoryId = state.value.category.id,
                            title = state.value.dishTitle,
                            description = state.value.dishDescription,
                            price = state.value.dishPrice,
                            imageUrl = state.value.dishImageUrl
                        )
                    )
                    _state.update { it.copy(
                        dishTitle = "",
                        dishPrice = 0.0,
                        dishImageUrl = "",
                        dishDescription = ""
                    ) }

                    _uiEvent.emit(UIEvent.ShowSnackbar("Dish ${if (dishId == 0) "Added" else "Updated"}"))
                }
            }
            DevToolsEvent.UpsertCategory -> {
                //TODO check blank fields
                viewModelScope.launch {
                    dishUseCases.upsertCategory(
                        category = DishCategory(
                            categoryName = state.value.categoryName
                        )
                    )
                    _state.update { it.copy(categoryName = "") }

                    _uiEvent.emit(UIEvent.ShowSnackbar("Category Added"))
                }
            }

            is DevToolsEvent.ChangeAction -> {
                _state.update { it.copy(
                    selectedAction = event.action
                ) }
            }

            is DevToolsEvent.SetCategory -> {
                _state.update { it.copy(
                    category = event.category
                ) }
            }

            is DevToolsEvent.SetCategoryName -> {
                _state.update { it.copy(
                    categoryName = event.categoryName
                ) }
            }
        }
    }

    sealed interface UIEvent{
        data class ShowSnackbar(val message: String): UIEvent
    }
}