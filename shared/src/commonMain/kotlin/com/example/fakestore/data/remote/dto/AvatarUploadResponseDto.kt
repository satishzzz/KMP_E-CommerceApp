// data/remote/dto/AvatarUploadResponseDto.kt  (NEW)
package com.example.fakestore.data.remote.dto

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@InternalSerializationApi @Serializable
data class AvatarUploadResponseDto(val url: String)