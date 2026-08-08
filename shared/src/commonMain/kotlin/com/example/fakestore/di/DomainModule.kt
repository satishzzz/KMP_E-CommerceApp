package com.example.fakestore.di

import com.example.fakestore.domain.usecase.GetProductDetailUseCase
import com.example.fakestore.domain.usecase.GetProductsUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetProductsUseCase(get()) }
    factory { GetProductDetailUseCase(get()) }
}
