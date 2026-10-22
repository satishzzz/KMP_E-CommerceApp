package com.example.fakestore.data.repository


import com.example.fakestore.data.mapper.toDomain
import com.example.fakestore.data.remote.ApiService
import com.example.fakestore.domain.model.ImageData
import com.example.fakestore.domain.model.Product
import com.example.fakestore.domain.model.User
import com.example.fakestore.domain.repository.UserRepository
import kotlinx.serialization.InternalSerializationApi

class UserRepositoryImpl(
    private val api: ApiService
) : UserRepository {

    override suspend fun getUserProfile(userId: Int): Result<User> = runCatching {
        api.getUserById(userId).toDomain()
    }

    @OptIn(InternalSerializationApi::class)
    override suspend fun uploadProfileImage(
        userId: Int,
        image: ImageData,
        onProgress: (Float) -> Unit
    ): Result<String> = runCatching {
        api.uploadAvatar(userId, image, onProgress).url
    }
}
