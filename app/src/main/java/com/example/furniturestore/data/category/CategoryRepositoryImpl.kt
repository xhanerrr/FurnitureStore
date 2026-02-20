package com.example.furniturestore.data.category

import com.example.furniturestore.data.category.datasource.FirestoreCategoryDataSource
import com.example.furniturestore.domain.model.Category
import com.example.furniturestore.domain.repository.category.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepositoryImpl @Inject constructor(
    private val dataSource: FirestoreCategoryDataSource
) : CategoryRepository {

    override fun observeCategories(): Flow<List<Category>> {
        return dataSource.observeCategories()
    }
}
