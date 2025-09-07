package com.example.store.features.di

import android.app.Application
import androidx.room.Room
import com.example.store.features.data.data_source.StoreDatabase
import com.example.store.features.data.repository.CartRepositoryImpl
import com.example.store.features.data.repository.DishCategoryRepositoryImpl
import com.example.store.features.data.repository.DishRepositoryImpl
import com.example.store.features.domain.repository.dish.DishCategoryRepository
import com.example.store.features.domain.repository.dish.DishRepository
import com.example.store.features.domain.repository.kart.CartRepository
import com.example.store.features.domain.use_cases.cart.CartUseCases
import com.example.store.features.domain.use_cases.cart.DecrementQuantityUseCase
import com.example.store.features.domain.use_cases.cart.DeleteItemUseCase
import com.example.store.features.domain.use_cases.cart.GetAllItemsUseCase
import com.example.store.features.domain.use_cases.cart.GetCartByDishIdUseCase
import com.example.store.features.domain.use_cases.cart.GetCartWithDishesUseCase
import com.example.store.features.domain.use_cases.cart.IncrementQuantityUseCase
import com.example.store.features.domain.use_cases.cart.UpsertItemUseCase
import com.example.store.features.domain.use_cases.dish.DishUseCases
import com.example.store.features.domain.use_cases.dish.GetAllCategoriesUseCase
import com.example.store.features.domain.use_cases.dish.GetAllDishesUseCase
import com.example.store.features.domain.use_cases.dish.GetDishByIdUseCase
import com.example.store.features.domain.use_cases.dish.GetDishesWithCategoriesUseCase
import com.example.store.features.domain.use_cases.dish.UpsertCategoryUseCase
import com.example.store.features.domain.use_cases.dish.UpsertDishUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDishDatabase(app: Application): StoreDatabase{
        return Room.databaseBuilder(
            app,
            StoreDatabase::class.java,
            StoreDatabase.DB_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideDishRepository(db: StoreDatabase): DishRepository {
        return DishRepositoryImpl(db.dishDao)
    }

    @Provides
    @Singleton
    fun provideDishCategoryRepository(db: StoreDatabase): DishCategoryRepository {
        return DishCategoryRepositoryImpl(db.dishDao)
    }

    @Provides
    @Singleton
    fun provideDishUseCases(
        dishRepository: DishRepository,
        categoryRepository: DishCategoryRepository
    ): DishUseCases {
        return DishUseCases(
            upsertCategory = UpsertCategoryUseCase(categoryRepository),
            getAllCategories = GetAllCategoriesUseCase(categoryRepository),
            upsertDish = UpsertDishUseCase(dishRepository),
            getAllDishes = GetAllDishesUseCase(dishRepository),
            getDishById = GetDishByIdUseCase(dishRepository),
            getDishesWithCategories = GetDishesWithCategoriesUseCase(dishRepository)
        )
    }

    @Provides
    @Singleton
    fun provideCartItemRepository(db: StoreDatabase): CartRepository{
        return CartRepositoryImpl(db.cartDao)
    }
    
    @Provides
    @Singleton
    fun provideCartItemUseCases(repository: CartRepository): CartUseCases{
        return CartUseCases(
            upsert = UpsertItemUseCase(repository),
            delete = DeleteItemUseCase(repository),
            getAllItems = GetAllItemsUseCase(repository),
            incrementQuantity = IncrementQuantityUseCase(repository),
            decrementQuantity = DecrementQuantityUseCase(repository),
            getCartWithDishes = GetCartWithDishesUseCase(repository),
            getCartByDishId = GetCartByDishIdUseCase(repository)
        )
    }
}