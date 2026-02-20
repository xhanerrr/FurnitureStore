package com.example.furniturestore.domain.repository.category

import com.example.furniturestore.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    fun observeCategories(): Flow<List<Category>>
}