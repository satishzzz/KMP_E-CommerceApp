package com.example.fakestore.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fakestore.domain.model.ImageData
import com.example.fakestore.domain.repository.UploadProfileImageUseCase
import com.example.fakestore.domain.usecase.GetUserProfileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val DEMO_USER_ID = 1

class ProfileViewModel(
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val uploadProfileImageUseCase: UploadProfileImageUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private val _uploadState = MutableStateFlow<AvatarUploadState>(AvatarUploadState.Idle)
    val uploadState: StateFlow<AvatarUploadState> = _uploadState.asStateFlow()

    private var lastImage: ImageData? = null

    init { loadProfile() }

    fun loadProfile() {
        viewModelScope.launch {
            _uiState.value = ProfileUiState.Loading
            getUserProfileUseCase(DEMO_USER_ID)
                .onSuccess { _uiState.value = ProfileUiState.Success(it) }
                .onFailure { _uiState.value = ProfileUiState.Error(it.message ?: "Something went wrong") }
        }
    }

    fun uploadAvatar(image: ImageData) {
        if (_uploadState.value is AvatarUploadState.Uploading) return
        lastImage = image
        viewModelScope.launch {
            _uploadState.value = AvatarUploadState.Uploading(0f)
            uploadProfileImageUseCase(DEMO_USER_ID, image) { progress ->
                // Guard: a late progress callback must not overwrite Success/Error
                _uploadState.update {
                    if (it is AvatarUploadState.Uploading)
                        AvatarUploadState.Uploading(progress) else it
                }
            }
                .onSuccess {
                    lastImage = null
                    _uploadState.value = AvatarUploadState.Success(it)
                }
                .onFailure {
                    _uploadState.value = AvatarUploadState.Error(it.message ?: "Upload failed")
                }
        }
    }

    fun retryUpload() {
        lastImage?.let { uploadAvatar(it) }
    }

    fun resetUploadState() {
        _uploadState.value = AvatarUploadState.Idle
    }
}