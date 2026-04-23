package com.zenithflow.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.zenithflow.app.data.dao.BookingDao
import com.zenithflow.app.data.database.converter.Converters
import com.zenithflow.app.data.entity.ZNFLBookingEntity

@Database(
    entities = [ZNFLBookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ZNFLSPRBTDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

