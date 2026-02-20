package com.example.furniturestore.domain.usecase.favorites

import com.example.furniturestore.domain.model.Favorite
import com.example.furniturestore.domain.repository.favorites.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoritesUseCase @Inject constructor(
    private val repo: FavoritesRepository
) {
    operator fun invoke() = repo.getFavorites()
}

