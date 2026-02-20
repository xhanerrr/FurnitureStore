package com.example.furniturestore.core.di

import com.example.furniturestore.data.cart.CartRepositoryImpl
import com.example.furniturestore.data.onboarding.OnboardingRepositoryImpl
import com.example.furniturestore.data.product.ProductRepositoryImpl
import com.example.furniturestore.data.category.CategoryRepositoryImpl
import com.example.furniturestore.data.favorites.FavoritesRepositoryImpl
import com.example.furniturestore.domain.repository.cart.CartRepository
import com.example.furniturestore.domain.repository.onboarding.OnboardingRepository
import com.example.furniturestore.domain.repository.product.ProductRepository
import com.example.furniturestore.domain.repository.category.CategoryRepository
import com.example.furniturestore.domain.repository.favorites.FavoritesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindOnboardingRepository(
        impl: OnboardingRepositoryImpl
    ): OnboardingRepository

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        impl: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(
        impl: CategoryRepositoryImpl
    ): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindFavoritesRepository(
        impl: FavoritesRepositoryImpl
    ): FavoritesRepository

    @Binds
    abstract fun bindCartRepository(
        impl: CartRepositoryImpl
    ): CartRepository
}

