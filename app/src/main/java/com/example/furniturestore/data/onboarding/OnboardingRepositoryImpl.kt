package com.example.furniturestore.data.onboarding

import com.example.furniturestore.data.onboarding.datasource.FirestoreOnboardingDataSource
import com.example.furniturestore.data.onboarding.mapper.toDomain
import com.example.furniturestore.domain.model.OnboardingItem
import com.example.furniturestore.domain.repository.onboarding.OnboardingRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OnboardingRepositoryImpl @Inject constructor(
    private val dataSource: FirestoreOnboardingDataSource
) : OnboardingRepository {

    override suspend fun getOnboardingItems(): Result<List<OnboardingItem>> {
        return dataSource.getOnboardingItems()
            .map { dtoList -> dtoList.map { it.toDomain() } }
    }
}


