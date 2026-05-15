package com.kalavidarabalaga.data.repository

import com.kalavidarabalaga.data.db.dao.BookingDao
import com.kalavidarabalaga.data.db.entities.BookingInquiry
import kotlinx.coroutines.flow.Flow

class BookingRepository(private val bookingDao: BookingDao) {

    fun getAllBookings(): Flow<List<BookingInquiry>> = bookingDao.getAllBookings()

    fun getBookingsForArtist(artistId: Long): Flow<List<BookingInquiry>> =
        bookingDao.getBookingsForArtist(artistId)

    fun getBookingById(id: Long): Flow<BookingInquiry?> = bookingDao.getBookingById(id)

    suspend fun insertBooking(booking: BookingInquiry): Long = bookingDao.insertBooking(booking)

    suspend fun updateStatus(id: Long, status: String) = bookingDao.updateStatus(id, status)
}
