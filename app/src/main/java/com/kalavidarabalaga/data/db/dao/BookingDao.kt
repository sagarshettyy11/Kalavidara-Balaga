package com.kalavidarabalaga.data.db.dao

import androidx.room.*
import com.kalavidarabalaga.data.db.entities.BookingInquiry
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: BookingInquiry): Long

    @Update
    suspend fun updateBooking(booking: BookingInquiry)

    @Query("SELECT * FROM bookings ORDER BY createdAt DESC")
    fun getAllBookings(): Flow<List<BookingInquiry>>

    @Query("SELECT * FROM bookings WHERE artistId = :artistId ORDER BY createdAt DESC")
    fun getBookingsForArtist(artistId: Long): Flow<List<BookingInquiry>>

    @Query("SELECT * FROM bookings WHERE id = :id")
    fun getBookingById(id: Long): Flow<BookingInquiry?>

    @Query("UPDATE bookings SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: Long, status: String)
}
