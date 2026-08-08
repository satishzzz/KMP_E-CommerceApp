package com.example.fakestore.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: RatingDto? = null
)

@Serializable
data class RatingDto(
    val rate: Double = 0.0,
    val count: Int = 0
)
