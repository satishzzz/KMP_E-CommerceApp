package com.example.fakestore.domain.repository

import com.example.fakestore.domain.model.ImageData

class UploadProfileImageUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(
        userId: Int,
        image: ImageData,
        onProgress: (Float) -> Unit = {}
    ): Result<String> = repository.uploadProfileImage(userId, image, onProgress)
}