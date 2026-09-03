package com.example.fakestore.android.navigation

object Routes {
    const val PRODUCT_LIST = "productList"
    const val PRODUCT_DETAIL = "productDetail/{productId}"
    fun productDetail(productId: Int) = "productDetail/$productId"

    const val USER_PROFILE = "userProfile"
}