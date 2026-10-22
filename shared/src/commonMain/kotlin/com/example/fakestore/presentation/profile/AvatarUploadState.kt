package com.example.fakestore.presentation.profile

sealed interface AvatarUploadState {
    object Idle: AvatarUploadState
    data class Uploading(val progress: Float) : AvatarUploadState
    data class Success(val url: String) : AvatarUploadState
    data class Error(val message: String) : AvatarUploadState
}