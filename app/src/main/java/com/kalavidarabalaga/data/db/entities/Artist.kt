package com.kalavidarabalaga.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "artists")
data class Artist(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val troupeName: String,
    val leadArtistName: String,
    val artForm: String,
    val district: String,
    val groupSize: Int,
    val instruments: String,
    val bio: String,
    val phoneNumber: String,
    val serviceAreas: String,
    val pricingHalfDay: Int,
    val pricingFullDay: Int,
    val pricingDestination: Int,
    val experienceYears: Int,
    val portfolioImages: String = "",
    val youtubeLink: String = "",
    val isVerified: Boolean = false,
    val rating: Float = 0f,
    val totalBookings: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
