package com.example.fakestore.di

import com.example.fakestore.domain.repository.UploadProfileImageUseCase
import com.example.fakestore.domain.usecase.GetProductDetailUseCase
import com.example.fakestore.domain.usecase.GetProductsUseCase
import com.example.fakestore.domain.usecase.GetUserProfileUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetProductsUseCase(get()) }
    factory { GetProductDetailUseCase(get()) }
    factory { GetUserProfileUseCase(get()) }
    factory { UploadProfileImageUseCase(get()) }
}
