package com.example.furniturestore.domain.usecase.favorites

import com.example.furniturestore.domain.repository.favorites.FavoritesRepository
import javax.inject.Inject

class RemoveFavoriteUseCase @Inject constructor(
    private val repo: FavoritesRepository
) {
    suspend operator fun invoke(id: String) = repo.removeFavorite(id)
}

