package com.zenithflow.app

import android.app.Application
import com.zenithflow.app.di.dataModule
import com.zenithflow.app.di.dispatcherModule
import com.zenithflow.app.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class ZNFLApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@ZNFLApplication)
            modules(appModules)
        }
    }
}