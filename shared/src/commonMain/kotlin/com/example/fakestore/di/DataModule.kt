package com.example.fakestore.di

import com.example.fakestore.data.remote.ProductApi
import com.example.fakestore.data.repository.ProductRepositoryImpl
import com.example.fakestore.domain.repository.ProductRepository
import org.koin.dsl.module

val dataModule = module {
    single { ProductApi(get()) }
    single<ProductRepository> { ProductRepositoryImpl(get()) }
}
