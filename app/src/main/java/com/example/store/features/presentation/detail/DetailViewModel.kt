package com.example.store.features.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.use_cases.cart.CartUseCases
import com.example.store.features.domain.use_cases.dish.DishUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val dishUseCases: DishUseCases,
    private val cartUseCases: CartUseCases
): ViewModel() {

    private val _state = MutableStateFlow(DetailState())
    val state: StateFlow<DetailState> = _state

    fun onInit(dishId: Int){
        viewModelScope.launch {
            val dish = dishUseCases.getDishById(dishId)
            dish?.let { dish ->
                _state.update { it.copy(currentDish = dish) }

                cartUseCases.getCartByDishId(dish.id).collect{ cartItem ->
                    _state.update { it.copy(cartItem = cartItem) }
                }
            }
        }
    }

    fun onEvent(event: DetailEvent){
        when(event){
            DetailEvent.AddToCart -> {
                state.value.currentDish?.let { dish ->
                    viewModelScope.launch {
                        cartUseCases.upsert(CartItem(dishId = dish.id))
                    }
                }
            }
            DetailEvent.IncreaseQuantity -> {
                state.value.currentDish?.let { dish ->
                    viewModelScope.launch {
                        cartUseCases.incrementQuantity(dish.id)
                    }
                }
            }
            DetailEvent.DecreaseQuantity -> {
                state.value.currentDish?.let { dish ->
                    viewModelScope.launch {
                        cartUseCases.decrementQuantity(dish.id)
                    }
                }
            }
        }
    }
}