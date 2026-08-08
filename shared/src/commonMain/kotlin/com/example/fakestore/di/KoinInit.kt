package com.example.fakestore.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

/**
 * Single entry point that wires up every layer.
 * Called from FakeStoreApplication.onCreate() on Android
 * and from doInitKoin() (invoked in iOSApp.init) on iOS.
 */
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            platformModule,
            dataModule,
            domainModule,
            presentationModule
        )
    }
}
