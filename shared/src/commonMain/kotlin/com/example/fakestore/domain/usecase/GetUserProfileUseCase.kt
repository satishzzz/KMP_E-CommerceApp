package com.example.fakestore.domain.usecase

import com.example.fakestore.domain.model.User
import com.example.fakestore.domain.repository.UserRepository

class GetUserProfileUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(id: Int): Result<User> = repository.getUserProfile(userId = id)
}