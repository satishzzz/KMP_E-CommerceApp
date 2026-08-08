package com.example.fakestore.di

import org.koin.core.module.Module

/**
 * Provides the platform-specific Ktor HttpClient (OkHttp on Android, Darwin on iOS).
 */
expect val platformModule: Module
