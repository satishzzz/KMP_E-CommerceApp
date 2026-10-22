package com.example.fakestore.di

import com.example.fakestore.presentation.productdetail.ProductDetailViewModel
import com.example.fakestore.presentation.productlist.ProductListViewModel
import com.example.fakestore.presentation.profile.ProfileViewModel
import org.koin.core.parameter.parametersOf
import org.koin.mp.KoinPlatform

/**
 * Thin, Swift-friendly facade over Koin so iOS code never has to deal with
 * Koin's generic `get()`/`parametersOf` API directly (SKIE exposes this
 * object and its methods as plain Swift functions/classes).
 */
object IosKoinHelper {

    fun doInitKoin() {
        initKoin()
    }

    fun productListViewModel(): ProductListViewModel =
        KoinPlatform.getKoin().get()

    fun productDetailViewModel(productId: Int): ProductDetailViewModel =
        KoinPlatform.getKoin().get { parametersOf(productId) }

    fun profileViewModel(): ProfileViewModel = KoinPlatform.getKoin().get()
}
