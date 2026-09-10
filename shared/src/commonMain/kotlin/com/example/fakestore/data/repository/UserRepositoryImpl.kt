package com.example.fakestore.data.repository


import com.example.fakestore.data.mapper.toDomain
import com.example.fakestore.data.remote.ApiService
import com.example.fakestore.domain.model.Product
import com.example.fakestore.domain.model.User
import com.example.fakestore.domain.repository.UserRepository

class UserRepositoryImpl(
    private val api: ApiService
) : UserRepository {

    override suspend fun getUserProfile(userId: Int): Result<User> = runCatching {
        api.getUserById(userId).toDomain()
    }
}
