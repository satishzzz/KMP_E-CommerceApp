package com.example.fakestore.di

import com.example.fakestore.data.remote.ApiService
import com.example.fakestore.data.repository.ProductRepositoryImpl
import com.example.fakestore.data.repository.UserRepositoryImpl
import com.example.fakestore.domain.repository.ProductRepository
import com.example.fakestore.domain.repository.UserRepository
import org.koin.dsl.module

val dataModule = module {
    single { ApiService(get()) } // single instance of ApiServe means
    single<ProductRepository> { ProductRepositoryImpl(get()) }//single instance of ProductRepository
    single<UserRepository> { UserRepositoryImpl(get()) }
}
