package com.example.fakestore.di

import com.example.fakestore.domain.model.ImageData
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.Foundation.NSData
import platform.posix.memcpy

object IosImageHelper {

    fun toImageData(data: NSData, fileName: String, mimeType: String): ImageData =
        ImageData(bytes = data.toByteArray(), fileName = fileName, mimeType = mimeType)

    @OptIn(ExperimentalForeignApi::class)
    private fun NSData.toByteArray(): ByteArray {
        val size = length.toInt()
        val result = ByteArray(size)
        if (size > 0) {
            result.usePinned { pinned ->
                memcpy(pinned.addressOf(0), this.bytes, this.length)
            }
        }
        return result
    }
}