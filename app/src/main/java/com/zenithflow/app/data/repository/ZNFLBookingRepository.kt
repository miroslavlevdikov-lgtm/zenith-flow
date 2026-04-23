package com.zenithflow.app.data.repository

import com.zenithflow.app.data.dao.BookingDao
import com.zenithflow.app.data.entity.ZNFLBookingEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class ZNFLBookingRepository(
    private val bookingDao: BookingDao,
    private val coroutineDispatcher: CoroutineDispatcher,
) {
    fun observeAll(): Flow<List<ZNFLBookingEntity>> {
        return bookingDao.observeAll()
    }

    suspend fun save(bookingEntity: ZNFLBookingEntity) {
        return withContext(coroutineDispatcher) {
            bookingDao.save(bookingEntity)
        }
    }

    suspend fun deleteByBookingNumber(bookingNumber: String) {
        withContext(coroutineDispatcher) {
            bookingDao.deleteByBookingNumber(bookingNumber)
        }
    }
}