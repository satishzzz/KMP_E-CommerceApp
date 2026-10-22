package com.example.fakestore.di

import com.example.fakestore.presentation.productdetail.ProductDetailViewModel
import com.example.fakestore.presentation.productlist.ProductListViewModel
import com.example.fakestore.presentation.profile.ProfileViewModel
import org.koin.dsl.module

val presentationModule = module {
    factory { ProductListViewModel(get()) }
    // productId is supplied at resolve-time: get { parametersOf(productId) }
    factory { params -> ProductDetailViewModel(params.get(), get()) }
    factory { ProfileViewModel(get(),get()) }
}
