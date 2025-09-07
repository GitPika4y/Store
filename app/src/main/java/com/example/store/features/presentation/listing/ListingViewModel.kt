package com.example.store.features.presentation.listing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.store.features.domain.model.dish.DishWithCategory
import com.example.store.features.domain.use_cases.dish.DishUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListingViewModel @Inject constructor(
    private val useCases: DishUseCases
): ViewModel() {

    private val _state = MutableStateFlow(ListingState())
    val state: StateFlow<ListingState> = _state


    init {
        viewModelScope.launch {
            combine(
                useCases.getAllCategories(),
                useCases.getAllDishes(),
                _state
            ) { categories, allDishes, currentState ->

                val filteredDishes = currentState.selectedCategoryId?.let { catId->
                    allDishes.filter { it.categoryId == catId }
                } ?: allDishes

                currentState.copy(
                    categories = categories,
                    dishes = filteredDishes
                )
            }.collect { newState ->
                _state.value = newState
           }
        }
    }

    fun onEvent(event: ListingEvent){
        when(event){
            is ListingEvent.SetCategoryFilter -> {
                _state.update { it.copy(selectedCategoryId = event.categoryId) }
            }
        }
    }
}