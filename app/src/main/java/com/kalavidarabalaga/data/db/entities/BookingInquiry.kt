package com.kalavidarabalaga.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class BookingStatus { PENDING, CONFIRMED, CANCELLED, COMPLETED }

@Entity(tableName = "bookings")
data class BookingInquiry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val artistId: Long,
    val artistName: String,
    val eventManagerName: String,
    val eventManagerPhone: String,
    val eventDate: String,
    val eventLocation: String,
    val eventDuration: String,
    val eventType: String,
    val budget: Int,
    val message: String,
    val status: String = BookingStatus.PENDING.name,
    val createdAt: Long = System.currentTimeMillis()
)
