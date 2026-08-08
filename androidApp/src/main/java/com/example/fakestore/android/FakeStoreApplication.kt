package com.example.fakestore.android

import android.app.Application
import com.example.fakestore.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class FakeStoreApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@FakeStoreApplication)
        }
    }
}
