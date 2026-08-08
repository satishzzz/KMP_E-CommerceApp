package com.example.fakestore.domain.repository

import com.example.fakestore.domain.model.Product

/**
 * Contract for accessing product data. The domain layer only knows about
 * this interface - it has no knowledge of network, database, or DTOs.
 */
interface ProductRepository {
    suspend fun getProducts(): Result<List<Product>>
    suspend fun getProductById(id: Int): Result<Product>
}
