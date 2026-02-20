package com.example.furniturestore.core.di

import com.example.furniturestore.data.onboarding.OnboardingPrefsRepositoryImpl
import com.example.furniturestore.domain.repository.onboarding.OnboardingPrefsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class OnboardingPrefsModule {

    @Binds
    @Singleton
    abstract fun bindOnboardingPrefsRepository(
        impl: OnboardingPrefsRepositoryImpl
    ): OnboardingPrefsRepository
}
