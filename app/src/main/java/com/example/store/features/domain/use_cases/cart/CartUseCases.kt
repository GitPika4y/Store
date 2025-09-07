package com.example.store.features.domain.use_cases.cart

data class CartUseCases (
    val upsert: UpsertItemUseCase,
    val delete: DeleteItemUseCase,
    val getAllItems: GetAllItemsUseCase,
    val incrementQuantity: IncrementQuantityUseCase,
    val decrementQuantity: DecrementQuantityUseCase,
    val getCartWithDishes: GetCartWithDishesUseCase,
    val getCartByDishId: GetCartByDishIdUseCase
)