package com.example.furniturestore.domain.usecase.category

import com.example.furniturestore.domain.model.Category
import com.example.furniturestore.domain.repository.category.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoryListUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke(): Flow<List<Category>> {
        return repository.observeCategories()
    }
}
