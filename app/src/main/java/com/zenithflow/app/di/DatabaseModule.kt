package com.zenithflow.app.di

import androidx.room.Room
import com.zenithflow.app.data.database.ZNFLSPRBTDatabase
import org.koin.dsl.module

private const val DB_NAME = "sprbt_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = ZNFLSPRBTDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<ZNFLSPRBTDatabase>().bookingDao()}

}