package com.kalavidarabalaga.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kalavidarabalaga.data.db.entities.BookingInquiry
import com.kalavidarabalaga.data.db.entities.BookingStatus
import com.kalavidarabalaga.ui.theme.*
import com.kalavidarabalaga.ui.viewmodel.BookingViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyBookingsScreen(
    onBack: () -> Unit,
    viewModel: BookingViewModel = viewModel()
) {
    val bookings by viewModel.allBookings.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(DeepSaffron, Saffron)))
            ) {
                Row(
                    modifier = Modifier.padding(start = 8.dp, end = 16.dp, top = 44.dp, bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = White)
                    }
                    Column {
                        Text("My Bookings", style = MaterialTheme.typography.headlineSmall, color = White, fontWeight = FontWeight.Bold)
                        Text("${bookings.size} total inquiries", style = MaterialTheme.typography.bodySmall, color = White.copy(0.8f))
                    }
                }
            }
        }
    ) { paddingValues ->
        if (bookings.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(NeutralLight)
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("📋", style = MaterialTheme.typography.displayLarge)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("No Bookings Yet", style = MaterialTheme.typography.headlineSmall, color = TextPrimary, fontWeight = FontWeight.Bold)
                    Text("Your booking inquiries will appear here", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(NeutralLight)
                    .padding(paddingValues),
                contentPadding = PaddingValues(bottom = 80.dp, top = 8.dp)
            ) {
                items(bookings) { booking ->
                    BookingCard(booking = booking, viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
private fun BookingCard(booking: BookingInquiry, viewModel: BookingViewModel) {
    val statusColor = when (booking.status) {
        BookingStatus.CONFIRMED.name -> TealGreen
        BookingStatus.CANCELLED.name -> ErrorRed
        BookingStatus.COMPLETED.name -> DeepMaroon
        else -> Saffron
    }
    val statusIcon = when (booking.status) {
        BookingStatus.CONFIRMED.name -> Icons.Default.CheckCircle
        BookingStatus.CANCELLED.name -> Icons.Default.Cancel
        BookingStatus.COMPLETED.name -> Icons.Default.EmojiEvents
        else -> Icons.Default.Schedule
    }

    val dateFormatted = try {
        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        sdf.format(Date(booking.createdAt))
    } catch (e: Exception) {
        "—"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    booking.artistName,
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(statusColor.copy(0.12f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Icon(statusIcon, null, tint = statusColor, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(booking.status, style = MaterialTheme.typography.labelSmall, color = statusColor, fontWeight = FontWeight.Bold)
                }
            }

            Divider(modifier = Modifier.padding(vertical = 10.dp), color = NeutralLight)

            InfoRow(Icons.Default.Person, "Manager", booking.eventManagerName)
            InfoRow(Icons.Default.Phone, "Contact", booking.eventManagerPhone)
            InfoRow(Icons.Default.CalendarToday, "Event Date", booking.eventDate)
            if (booking.eventLocation.isNotEmpty()) InfoRow(Icons.Default.LocationOn, "Location", booking.eventLocation)
            if (booking.eventType.isNotEmpty()) InfoRow(Icons.Default.Celebration, "Event Type", booking.eventType)
            if (booking.budget > 0) InfoRow(Icons.Default.CurrencyRupee, "Budget", "₹${booking.budget}")
            InfoRow(Icons.Default.AccessTime, "Submitted", dateFormatted)

            if (booking.message.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = PaleSaffron),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        booking.message,
                        style = MaterialTheme.typography.bodySmall,
                        color = DeepSaffron,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            if (booking.status == BookingStatus.PENDING.name) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { viewModel.updateStatus(booking.id, BookingStatus.CONFIRMED.name) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TealGreen)
                    ) {
                        Icon(Icons.Default.Check, null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Confirm")
                    }
                    OutlinedButton(
                        onClick = { viewModel.updateStatus(booking.id, BookingStatus.CANCELLED.name) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorRed)
                    ) {
                        Icon(Icons.Default.Close, null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Decline")
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Saffron, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text("$label: ", style = MaterialTheme.typography.labelMedium, color = TextSecondary, fontWeight = FontWeight.SemiBold)
        Text(value, style = MaterialTheme.typography.bodySmall, color = TextPrimary)
    }
}
