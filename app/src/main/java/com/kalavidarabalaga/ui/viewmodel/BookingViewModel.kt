package com.kalavidarabalaga.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kalavidarabalaga.KalavidaraApp
import com.kalavidarabalaga.data.db.entities.BookingInquiry
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BookingViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as KalavidaraApp).bookingRepository
    private val artistRepository = (application as KalavidaraApp).artistRepository

    val allBookings: StateFlow<List<BookingInquiry>> = repository.getAllBookings()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun submitBooking(booking: BookingInquiry, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            repository.insertBooking(booking)
            artistRepository.incrementBookingCount(booking.artistId)
            onSuccess()
        }
    }

    fun updateStatus(id: Long, status: String) {
        viewModelScope.launch {
            repository.updateStatus(id, status)
        }
    }
}
