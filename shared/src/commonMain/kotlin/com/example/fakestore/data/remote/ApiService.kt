package com.example.fakestore.data.remote

import com.example.fakestore.data.remote.dto.AvatarUploadResponseDto
import com.example.fakestore.data.remote.dto.ProductDto
import com.example.fakestore.data.remote.dto.UserDto
import com.example.fakestore.domain.model.ImageData
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.onUpload
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.get
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import kotlinx.serialization.InternalSerializationApi

/**
 * Talks to the Fake Store API (https://fakestoreapi.com).
 */
class ApiService(
    private val httpClient: HttpClient
) {
    suspend fun getProducts(): List<ProductDto> =
        httpClient.get("$BASE_URL/products").body()

    suspend fun getProductById(id: Int): ProductDto =
        httpClient.get("$BASE_URL/products/$id").body()

    suspend fun getUserById(id: Int): UserDto =
        httpClient.get("$BASE_URL/users/$id").body()
    @OptIn(InternalSerializationApi::class)
    suspend fun uploadAvatar(
        userId: Int,
        image: ImageData,
        onProgress: (Float) -> Unit
    ): AvatarUploadResponseDto =
        httpClient.submitFormWithBinaryData(
            url = avatarUploadUrl(userId),
            formData = formData {
                append(
                    key = "avatar", // multipart field name your backend expects
                    value = image.bytes,
                    headers = Headers.build {
                        append(HttpHeaders.ContentType, image.mimeType)
                        append(HttpHeaders.ContentDisposition, "filename=\"${image.fileName}\"")
                    }
                )
            }
        ) {
            onUpload { bytesSentTotal, contentLength ->
                if (contentLength > 0) {
                    onProgress((bytesSentTotal.toFloat() / contentLength).coerceIn(0f, 1f))
                }
            }
        }.body()

    private companion object {
        const val BASE_URL = "https://fakestoreapi.com"
        const val UPLOAD_BASE_URL = "https://your-backend.example.com"
        fun avatarUploadUrl(userId: Int) = "$UPLOAD_BASE_URL/users/$userId/avatar"
    }
}
