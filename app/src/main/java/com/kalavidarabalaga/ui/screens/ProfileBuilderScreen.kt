package com.kalavidarabalaga.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kalavidarabalaga.data.db.entities.Artist
import com.kalavidarabalaga.ui.theme.*
import com.kalavidarabalaga.ui.viewmodel.ArtistViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileBuilderScreen(
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: ArtistViewModel = viewModel()
) {
    var troupeName by remember { mutableStateOf("") }
    var leadArtistName by remember { mutableStateOf("") }
    var artForm by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("") }
    var groupSize by remember { mutableStateOf("") }
    var instruments by remember { mutableStateOf("") }
    var bio by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var serviceAreas by remember { mutableStateOf("") }
    var pricingHalfDay by remember { mutableStateOf("") }
    var pricingFullDay by remember { mutableStateOf("") }
    var pricingDestination by remember { mutableStateOf("") }
    var experienceYears by remember { mutableStateOf("") }
    var youtubeLink by remember { mutableStateOf("") }
    var expandedArtForm by remember { mutableStateOf(false) }
    var expandedDistrict by remember { mutableStateOf(false) }
    var showSuccess by remember { mutableStateOf(false) }

    val artForms = listOf("Dollu Kunitha", "Pooja Kunitha", "Gorava Kunitha", "Yakshagana", "Veeragase", "Lambani Folk Dance", "Kamsale", "Kolata", "Puja Kunitha", "Other")
    val karnatakaDistricts = listOf("Bengaluru Urban", "Bengaluru Rural", "Mysuru", "Mandya", "Hassan", "Tumkur", "Davangere", "Haveri", "Shimoga", "Chitradurga", "Bellary", "Hospet", "Bidar", "Kalaburagi", "Dharwad", "Belagavi", "Uttara Kannada", "Udupi", "Mangaluru", "Kodagu", "Chikkamagaluru", "Raichur", "Koppal", "Yadgir", "Vijayapura", "Bagalkot", "Gadag", "Ramanagara", "Chamarajanagar")

    if (showSuccess) {
        AlertDialog(
            onDismissRequest = onSuccess,
            icon = { Text("🎉", style = MaterialTheme.typography.displayMedium) },
            title = { Text("Profile Created!", style = MaterialTheme.typography.headlineMedium, color = TealGreen, fontWeight = FontWeight.Bold) },
            text = { Text("Your troupe profile has been created successfully! Event managers can now discover and book you.", style = MaterialTheme.typography.bodyMedium, color = TextSecondary) },
            confirmButton = {
                Button(onClick = onSuccess, colors = ButtonDefaults.buttonColors(containerColor = TealGreen), shape = RoundedCornerShape(12.dp)) {
                    Text("View Dashboard", fontWeight = FontWeight.Bold)
                }
            },
            containerColor = White,
            shape = RoundedCornerShape(20.dp)
        )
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
                        Text("Build Your Profile", style = MaterialTheme.typography.headlineSmall, color = White, fontWeight = FontWeight.Bold)
                        Text("Troupe Registration", style = MaterialTheme.typography.bodySmall, color = White.copy(0.8f))
                    }
                }
            }
        },
        bottomBar = {
            Surface(shadowElevation = 8.dp, color = White) {
                Button(
                    onClick = {
                        if (troupeName.isNotBlank() && leadArtistName.isNotBlank() && artForm.isNotBlank()) {
                            viewModel.insertArtist(
                                Artist(
                                    troupeName = troupeName,
                                    leadArtistName = leadArtistName,
                                    artForm = artForm,
                                    district = district,
                                    groupSize = groupSize.toIntOrNull() ?: 0,
                                    instruments = instruments,
                                    bio = bio,
                                    phoneNumber = phoneNumber,
                                    serviceAreas = serviceAreas,
                                    pricingHalfDay = pricingHalfDay.toIntOrNull() ?: 0,
                                    pricingFullDay = pricingFullDay.toIntOrNull() ?: 0,
                                    pricingDestination = pricingDestination.toIntOrNull() ?: 0,
                                    experienceYears = experienceYears.toIntOrNull() ?: 0,
                                    youtubeLink = youtubeLink
                                )
                            )
                            showSuccess = true
                        }
                    },
                    enabled = troupeName.isNotBlank() && leadArtistName.isNotBlank() && artForm.isNotBlank() && phoneNumber.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp)
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Saffron)
                ) {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Create Profile", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(NeutralLight)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            ProfileSection(title = "Troupe Identity", icon = Icons.Default.Groups) {
                PFormField(value = troupeName, onValueChange = { troupeName = it }, label = "Troupe Name *", icon = Icons.Default.Groups)
                Spacer(modifier = Modifier.height(12.dp))
                PFormField(value = leadArtistName, onValueChange = { leadArtistName = it }, label = "Lead Artist Name *", icon = Icons.Default.Person)
                Spacer(modifier = Modifier.height(12.dp))

                ExposedDropdownMenuBox(expanded = expandedArtForm, onExpandedChange = { expandedArtForm = !expandedArtForm }) {
                    OutlinedTextField(
                        value = artForm,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Art Form *") },
                        leadingIcon = { Icon(Icons.Default.MusicNote, contentDescription = null, tint = Saffron) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedArtForm) },
                        modifier = Modifier.fillMaxWidth().menuAnchor(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Saffron, focusedLabelColor = Saffron)
                    )
                    ExposedDropdownMenu(expanded = expandedArtForm, onDismissRequest = { expandedArtForm = false }) {
                        artForms.forEach { form ->
                            DropdownMenuItem(text = { Text(form) }, onClick = { artForm = form; expandedArtForm = false })
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                ExposedDropdownMenuBox(expanded = expandedDistrict, onExpandedChange = { expandedDistrict = !expandedDistrict }) {
                    OutlinedTextField(
                        value = district,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Home District") },
                        leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = Saffron) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedDistrict) },
                        modifier = Modifier.fillMaxWidth().menuAnchor(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Saffron, focusedLabelColor = Saffron)
                    )
                    ExposedDropdownMenu(expanded = expandedDistrict, onDismissRequest = { expandedDistrict = false }) {
                        karnatakaDistricts.forEach { d ->
                            DropdownMenuItem(text = { Text(d) }, onClick = { district = d; expandedDistrict = false })
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    PFormField(value = groupSize, onValueChange = { groupSize = it }, label = "Group Size", icon = Icons.Default.Group, keyboardType = KeyboardType.Number, modifier = Modifier.weight(1f))
                    PFormField(value = experienceYears, onValueChange = { experienceYears = it }, label = "Experience (years)", icon = Icons.Default.Timeline, keyboardType = KeyboardType.Number, modifier = Modifier.weight(1f))
                }
            }

            ProfileSection(title = "Contact & Bio", icon = Icons.Default.ContactPhone) {
                PFormField(value = phoneNumber, onValueChange = { phoneNumber = it }, label = "Phone Number *", icon = Icons.Default.Phone, keyboardType = KeyboardType.Phone)
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = bio,
                    onValueChange = { bio = it },
                    label = { Text("About Your Troupe") },
                    leadingIcon = { Icon(Icons.Default.Info, contentDescription = null, tint = Saffron) },
                    modifier = Modifier.fillMaxWidth().height(120.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Saffron, focusedLabelColor = Saffron),
                    maxLines = 4,
                    placeholder = { Text("Describe your troupe, its history, achievements...") }
                )
            }

            ProfileSection(title = "Instruments & Service", icon = Icons.Default.MusicNote) {
                PFormField(value = instruments, onValueChange = { instruments = it }, label = "Instruments (comma separated)", icon = Icons.Default.MusicNote)
                Spacer(modifier = Modifier.height(12.dp))
                PFormField(value = serviceAreas, onValueChange = { serviceAreas = it }, label = "Service Areas (comma separated)", icon = Icons.Default.Map)
                Spacer(modifier = Modifier.height(12.dp))
                PFormField(value = youtubeLink, onValueChange = { youtubeLink = it }, label = "YouTube Video Link (optional)", icon = Icons.Default.VideoLibrary)
            }

            ProfileSection(title = "Pricing (₹)", icon = Icons.Default.CurrencyRupee) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    PFormField(value = pricingHalfDay, onValueChange = { pricingHalfDay = it }, label = "Half Day", icon = Icons.Default.CurrencyRupee, keyboardType = KeyboardType.Number, modifier = Modifier.weight(1f))
                    PFormField(value = pricingFullDay, onValueChange = { pricingFullDay = it }, label = "Full Day", icon = Icons.Default.CurrencyRupee, keyboardType = KeyboardType.Number, modifier = Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(12.dp))
                PFormField(value = pricingDestination, onValueChange = { pricingDestination = it }, label = "Destination Event", icon = Icons.Default.CurrencyRupee, keyboardType = KeyboardType.Number)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ProfileSection(title: String, icon: ImageVector, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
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
private fun PFormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    modifier: Modifier = Modifier.fillMaxWidth()
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = Saffron) },
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Saffron, focusedLabelColor = Saffron),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true
    )
}
