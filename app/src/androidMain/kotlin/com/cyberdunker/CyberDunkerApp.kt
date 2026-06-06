package com.cyberdunker

import android.app.Application
import com.cyberdunker.di.androidModule
import com.cyberdunker.di.commonModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class CyberDunkerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@CyberDunkerApp)
            modules(commonModule, androidModule)
        }
    }
}
