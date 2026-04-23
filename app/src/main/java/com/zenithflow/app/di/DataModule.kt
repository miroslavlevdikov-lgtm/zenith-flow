package com.zenithflow.app.di

import com.zenithflow.app.data.repository.ZNFLBookingRepository
import com.zenithflow.app.data.repository.SPRBTOnboardingRepo
import com.zenithflow.app.data.repository.ZNFLServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        SPRBTOnboardingRepo(
            sprbtOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ZNFLServiceRepository() }

    single{
        ZNFLBookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}