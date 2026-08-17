package com.azaddigital.pos

import android.app.Application
import com.azaddigital.pos.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class AzadPosApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@AzadPosApplication)
            modules(appModule)
        }
    }
}
