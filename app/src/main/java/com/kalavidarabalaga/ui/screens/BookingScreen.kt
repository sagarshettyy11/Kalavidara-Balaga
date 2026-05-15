package com.kalavidarabalaga.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kalavidarabalaga.data.db.entities.BookingInquiry
import com.kalavidarabalaga.ui.theme.*
import com.kalavidarabalaga.ui.viewmodel.BookingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    artistId: Long,
    artistName: String,
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: BookingViewModel = viewModel()
) {
    var managerName by remember { mutableStateOf("") }
    var managerPhone by remember { mutableStateOf("") }
    var eventDate by remember { mutableStateOf("") }
    var eventLocation by remember { mutableStateOf("") }
    var eventType by remember { mutableStateOf("") }
    var eventDuration by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var showSuccess by remember { mutableStateOf(false) }

    val eventTypes = listOf("Wedding", "Corporate Event", "Festival", "Temple Jatra", "Cultural Show", "Birthday", "Other")
    var expandedEventType by remember { mutableStateOf(false) }

    if (showSuccess) {
        SuccessDialog(artistName = artistName) {
            onSuccess()
        }
    }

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
                        Text(
                            "Booking Inquiry",
                            style = MaterialTheme.typography.headlineSmall,
                            color = White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            artistName,
                            style = MaterialTheme.typography.bodyMedium,
                            color = White.copy(0.85f)
                        )
                    }
                }
            }
        },
        bottomBar = {
            Surface(shadowElevation = 8.dp, color = White) {
                Button(
                    onClick = {
                        if (managerName.isNotBlank() && managerPhone.isNotBlank() && eventDate.isNotBlank()) {
                            viewModel.submitBooking(
                                BookingInquiry(
                                    artistId = artistId,
                                    artistName = artistName,
                                    eventManagerName = managerName,
                                    eventManagerPhone = managerPhone,
                                    eventDate = eventDate,
                                    eventLocation = eventLocation,
                                    eventDuration = eventDuration,
                                    eventType = eventType,
                                    budget = budget.toIntOrNull() ?: 0,
                                    message = message
                                )
                            )
                            showSuccess = true
                        }
                    },
                    enabled = managerName.isNotBlank() && managerPhone.isNotBlank() && eventDate.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp)
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Saffron)
                ) {
                    Icon(Icons.Default.Send, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Submit Booking Inquiry", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(NeutralLight)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = PaleSaffron)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = Saffron)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        "Fill in your event details and the troupe will get back to you within 24 hours.",
                        style = MaterialTheme.typography.bodySmall,
                        color = DeepSaffron
                    )
                }
            }

            FormSection(title = "Your Details", icon = Icons.Default.Person) {
                FormField(
                    value = managerName,
                    onValueChange = { managerName = it },
                    label = "Your Full Name *",
                    icon = Icons.Default.Person
                )
                Spacer(modifier = Modifier.height(12.dp))
                FormField(
                    value = managerPhone,
                    onValueChange = { managerPhone = it },
                    label = "Phone Number *",
                    icon = Icons.Default.Phone,
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Phone
                )
            }

            FormSection(title = "Event Details", icon = Icons.Default.Event) {
                FormField(
                    value = eventDate,
                    onValueChange = { eventDate = it },
                    label = "Event Date *  (DD/MM/YYYY)",
                    icon = Icons.Default.CalendarToday
                )
                Spacer(modifier = Modifier.height(12.dp))
                FormField(
                    value = eventLocation,
                    onValueChange = { eventLocation = it },
                    label = "Event Location / Venue",
                    icon = Icons.Default.LocationOn
                )
                Spacer(modifier = Modifier.height(12.dp))

                ExposedDropdownMenuBox(
                    expanded = expandedEventType,
                    onExpandedChange = { expandedEventType = !expandedEventType }
                ) {
                    OutlinedTextField(
                        value = if (eventType.isEmpty()) "" else eventType,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Event Type") },
                        leadingIcon = { Icon(Icons.Default.Celebration, contentDescription = null, tint = Saffron) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedEventType) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Saffron,
                            focusedLabelColor = Saffron
                        )
                    )
                    ExposedDropdownMenu(
                        expanded = expandedEventType,
                        onDismissRequest = { expandedEventType = false }
                    ) {
                        eventTypes.forEach { type ->
                            DropdownMenuItem(
                                text = { Text(type) },
                                onClick = {
                                    eventType = type
                                    expandedEventType = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                FormField(
                    value = eventDuration,
                    onValueChange = { eventDuration = it },
                    label = "Duration (e.g., 2 hours, Full Day)",
                    icon = Icons.Default.Timer
                )
            }

            FormSection(title = "Budget & Message", icon = Icons.Default.CurrencyRupee) {
                FormField(
                    value = budget,
                    onValueChange = { budget = it },
                    label = "Your Budget (₹)",
                    icon = Icons.Default.CurrencyRupee,
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Additional Message / Requirements") },
                    leadingIcon = { Icon(Icons.Default.Message, contentDescription = null, tint = Saffron) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Saffron,
                        focusedLabelColor = Saffron
                    ),
                    maxLines = 4
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun FormSection(
    title: String,
    icon: ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = Saffron, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
            }
            Divider(modifier = Modifier.padding(vertical = 10.dp), color = NeutralLight)
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: androidx.compose.ui.text.input.KeyboardType = androidx.compose.ui.text.input.KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = Saffron) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Saffron,
            focusedLabelColor = Saffron
        ),
        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = keyboardType),
        singleLine = true
    )
}

@Composable
private fun SuccessDialog(artistName: String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Text("✅", style = MaterialTheme.typography.displayMedium)
        },
        title = {
            Text(
                "Inquiry Sent!",
                style = MaterialTheme.typography.headlineMedium,
                color = TealGreen,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Text(
                "Your booking inquiry has been sent to $artistName. They will contact you within 24 hours.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = TealGreen),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Great!", fontWeight = FontWeight.Bold)
            }
        },
        containerColor = White,
        shape = RoundedCornerShape(20.dp)
    )
}
