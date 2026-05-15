package com.kalavidarabalaga

import android.app.Application
import com.kalavidarabalaga.data.db.AppDatabase
import com.kalavidarabalaga.data.repository.ArtistRepository
import com.kalavidarabalaga.data.repository.BookingRepository

class KalavidaraApp : Application() {

    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
    val artistRepository: ArtistRepository by lazy { ArtistRepository(database.artistDao()) }
    val bookingRepository: BookingRepository by lazy { BookingRepository(database.bookingDao()) }

    override fun onCreate() {
        super.onCreate()
    }
}
