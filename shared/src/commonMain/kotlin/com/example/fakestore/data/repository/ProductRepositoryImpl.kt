package com.example.fakestore.data.repository

import com.example.fakestore.data.mapper.toDomain
import com.example.fakestore.data.remote.ProductApi
import com.example.fakestore.domain.model.Product
import com.example.fakestore.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: ProductApi
) : ProductRepository {

    override suspend fun getProducts(): Result<List<Product>> = runCatching {
        api.getProducts().map { it.toDomain() }
    }

    override suspend fun getProductById(id: Int): Result<Product> = runCatching {
        api.getProductById(id).toDomain()
    }
}
