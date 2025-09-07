package com.example.store.features.domain.use_cases.dish

data class DishUseCases (
    val upsertCategory: UpsertCategoryUseCase,
    val getAllCategories: GetAllCategoriesUseCase,
    val upsertDish: UpsertDishUseCase,
    val getDishById: GetDishByIdUseCase,
    val getAllDishes: GetAllDishesUseCase,
    val getDishesWithCategories: GetDishesWithCategoriesUseCase
)