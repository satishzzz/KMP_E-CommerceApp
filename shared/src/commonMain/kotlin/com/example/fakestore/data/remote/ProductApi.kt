package com.example.fakestore.data.remote

import com.example.fakestore.data.remote.dto.ProductDto
import com.example.fakestore.data.remote.dto.UserDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

/**
 * Talks to the Fake Store API (https://fakestoreapi.com).
 */
class ProductApi(
    private val httpClient: HttpClient
) {
    suspend fun getProducts(): List<ProductDto> =
        httpClient.get("$BASE_URL/products").body()

    suspend fun getProductById(id: Int): ProductDto =
        httpClient.get("$BASE_URL/products/$id").body()

    suspend fun getUserById(id: Int): UserDto =
        httpClient.get("$BASE_URL/users/$id").body()


    private companion object {
        const val BASE_URL = "https://fakestoreapi.com"
    }
}
