package com.example.fakestore.data.mapper

import com.example.fakestore.data.remote.dto.ProductDto
import com.example.fakestore.domain.model.Product
import com.example.fakestore.domain.model.Rating

fun ProductDto.toDomain(): Product = Product(
    id = id,
    title = title,
    price = price,
    description = description,
    category = category,
    imageUrl = image,
    rating = Rating(
        rate = rating?.rate ?: 0.0,
        count = rating?.count ?: 0
    )
)
