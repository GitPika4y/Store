package com.example.store.features.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.store.features.domain.use_cases.cart.CartUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor (
    private val useCase: CartUseCases
): ViewModel() {

    private val _state = MutableStateFlow(CartState())
    val state: StateFlow<CartState> = _state

    init {
        viewModelScope.launch {
            useCase.getCartWithDishes().collect{ cwdList ->
                _state.update { it.copy(
                    cartItems = cwdList
                ) }
            }
        }
    }

    fun onEvent(event: CartEvent){
        when(event){
            is CartEvent.DecreaseQuantity -> {
                viewModelScope.launch {
                    useCase.decrementQuantity(event.dishId)
                }
            }
            is CartEvent.IncreaseQuantity -> {
                viewModelScope.launch {
                    useCase.incrementQuantity(event.dishId)
                }
            }
            is CartEvent.RemoveFromCart -> {
                viewModelScope.launch {
                    useCase.delete(event.cart)
                }
            }
        }
    }
}