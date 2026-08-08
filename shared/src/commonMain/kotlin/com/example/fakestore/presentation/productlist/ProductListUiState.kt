package com.example.fakestore.presentation.productlist

import com.example.fakestore.domain.model.Product

sealed interface ProductListUiState {
    data object Loading : ProductListUiState
    data class Success(val products: List<Product>) : ProductListUiState
    data class Error(val message: String) : ProductListUiState
}
