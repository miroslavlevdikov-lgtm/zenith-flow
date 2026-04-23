package com.zenithflow.app.di

import com.zenithflow.app.data.datastore.SPRBTOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { SPRBTOnboardingPrefs(androidContext()) }
}