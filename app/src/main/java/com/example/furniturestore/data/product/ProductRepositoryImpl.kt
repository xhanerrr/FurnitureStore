package com.example.furniturestore.data.product

import com.example.furniturestore.data.product.datasource.FirestoreProductDataSource
import com.example.furniturestore.domain.model.Product
import com.example.furniturestore.domain.repository.product.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val dataSource: FirestoreProductDataSource
) : ProductRepository {

    override fun observeProducts(): Flow<List<Product>> {
        return dataSource.observeProducts()
    }

    override suspend fun getProductDetail(id: String): Product {
        return dataSource.getProductDetail(id)
    }
}
