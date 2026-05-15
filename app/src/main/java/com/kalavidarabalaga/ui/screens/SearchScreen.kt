package com.kalavidarabalaga.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kalavidarabalaga.data.db.entities.Artist
import com.kalavidarabalaga.ui.theme.*
import com.kalavidarabalaga.ui.viewmodel.ArtistViewModel
import com.kalavidarabalaga.ui.viewmodel.SearchFilters

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onArtistClick: (Long) -> Unit,
    onBack: () -> Unit,
    viewModel: ArtistViewModel = viewModel()
) {
    val artists by viewModel.filteredArtists.collectAsStateWithLifecycle()
    val districts by viewModel.districts.collectAsStateWithLifecycle()
    val artForms by viewModel.artForms.collectAsStateWithLifecycle()
    val filters by viewModel.searchFilters.collectAsStateWithLifecycle()

    var keyword by remember { mutableStateOf("") }
    var showFilters by remember { mutableStateOf(false) }
    var selectedDistrict by remember { mutableStateOf("") }
    var selectedArtForm by remember { mutableStateOf("") }
    var maxBudget by remember { mutableStateOf(50000f) }

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(DeepSaffron, Saffron)))
            ) {
                Column(modifier = Modifier.padding(start = 8.dp, end = 16.dp, top = 44.dp, bottom = 12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = White)
                        }
                        Text(
                            "Search Artists",
                            style = MaterialTheme.typography.headlineSmall,
                            color = White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        IconButton(onClick = { showFilters = !showFilters }) {
                            Icon(
                                if (showFilters) Icons.Default.FilterListOff else Icons.Default.FilterList,
                                contentDescription = "Filter",
                                tint = White
                            )
                        }
                    }
                    OutlinedTextField(
                        value = keyword,
                        onValueChange = {
                            keyword = it
                            viewModel.updateFilters(filters.copy(keyword = it))
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        placeholder = { Text("Search troupe name, art form, district...", color = White.copy(0.7f)) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = White) },
                        trailingIcon = {
                            if (keyword.isNotEmpty()) {
                                IconButton(onClick = {
                                    keyword = ""
                                    viewModel.updateFilters(filters.copy(keyword = ""))
                                }) {
                                    Icon(Icons.Default.Close, contentDescription = "Clear", tint = White)
                                }
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = White,
                            unfocusedBorderColor = White.copy(0.5f),
                            focusedTextColor = White,
                            unfocusedTextColor = White,
                            cursorColor = White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(NeutralLight)
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            if (showFilters) {
                item {
                    FilterPanel(
                        districts = districts,
                        artForms = artForms,
                        selectedDistrict = selectedDistrict,
                        selectedArtForm = selectedArtForm,
                        maxBudget = maxBudget,
                        onDistrictSelected = {
                            selectedDistrict = it
                            viewModel.updateFilters(filters.copy(district = it, keyword = keyword))
                        },
                        onArtFormSelected = {
                            selectedArtForm = it
                            viewModel.updateFilters(filters.copy(artForm = it, keyword = keyword))
                        },
                        onBudgetChanged = {
                            maxBudget = it
                            viewModel.updateFilters(filters.copy(maxBudget = it.toInt(), keyword = keyword))
                        },
                        onClearFilters = {
                            selectedDistrict = ""
                            selectedArtForm = ""
                            maxBudget = 50000f
                            viewModel.clearFilters()
                        }
                    )
                }
            }
            item {
                Padding(horizontal = 16.dp, vertical = 8.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "${artists.size} Artists Found",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "Sorted by rating",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
            }
            if (artists.isEmpty()) {
                item {
                    EmptySearchResult()
                }
            } else {
                items(artists) { artist ->
                    SearchArtistCard(artist = artist, onClick = { onArtistClick(artist.id) })
                }
            }
        }
    }
}

@Composable
private fun FilterPanel(
    districts: List<String>,
    artForms: List<String>,
    selectedDistrict: String,
    selectedArtForm: String,
    maxBudget: Float,
    onDistrictSelected: (String) -> Unit,
    onArtFormSelected: (String) -> Unit,
    onBudgetChanged: (Float) -> Unit,
    onClearFilters: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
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
                Text("Filters", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = TextPrimary)
                TextButton(onClick = onClearFilters) {
                    Text("Clear All", color = Saffron)
                }
            }
            Divider(color = NeutralLight)
            Spacer(modifier = Modifier.height(12.dp))

            Text("District", style = MaterialTheme.typography.labelLarge, color = TextSecondary, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))
            DropdownSelector(
                options = listOf("All Districts") + districts,
                selected = if (selectedDistrict.isEmpty()) "All Districts" else selectedDistrict,
                onSelected = { onDistrictSelected(if (it == "All Districts") "" else it) },
                label = "Select District"
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("Art Form", style = MaterialTheme.typography.labelLarge, color = TextSecondary, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))
            DropdownSelector(
                options = listOf("All Art Forms") + artForms,
                selected = if (selectedArtForm.isEmpty()) "All Art Forms" else selectedArtForm,
                onSelected = { onArtFormSelected(if (it == "All Art Forms") "" else it) },
                label = "Select Art Form"
            )

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Max Budget", style = MaterialTheme.typography.labelLarge, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                Text("₹${maxBudget.toInt() / 1000}K", style = MaterialTheme.typography.labelLarge, color = Saffron, fontWeight = FontWeight.Bold)
            }
            Slider(
                value = maxBudget,
                onValueChange = onBudgetChanged,
                valueRange = 5000f..50000f,
                steps = 8,
                colors = SliderDefaults.colors(thumbColor = Saffron, activeTrackColor = Saffron)
            )
        }
    }
}

@Composable
private fun DropdownSelector(
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit,
    label: String
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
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
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchArtistCard(artist: Artist, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(Brush.linearGradient(listOf(LightSaffron, GoldenYellow)), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(artFormEmoji(artist.artForm), style = MaterialTheme.typography.headlineLarge)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        artist.troupeName,
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    if (artist.isVerified) {
                        Icon(Icons.Default.Verified, null, tint = TealGreen, modifier = Modifier.size(18.dp))
                    }
                }
                AssistChip(
                    onClick = {},
                    label = { Text(artist.artForm, style = MaterialTheme.typography.labelSmall) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = PaleSaffron,
                        labelColor = DeepSaffron
                    ),
                    border = null
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, null, tint = TextSecondary, modifier = Modifier.size(14.dp))
                        Text(" ${artist.district}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Group, null, tint = TextSecondary, modifier = Modifier.size(14.dp))
                        Text(" ${artist.groupSize}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, null, tint = GoldenYellow, modifier = Modifier.size(14.dp))
                        Text(" ${artist.rating}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Half Day", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        Text(
                            "₹${artist.pricingHalfDay}",
                            style = MaterialTheme.typography.titleMedium,
                            color = TealGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column {
                        Text("Full Day", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        Text(
                            "₹${artist.pricingFullDay}",
                            style = MaterialTheme.typography.titleMedium,
                            color = TealGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column {
                        Text("${artist.totalBookings} bookings", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        Text(
                            "${artist.experienceYears} yrs exp",
                            style = MaterialTheme.typography.labelMedium,
                            color = Maroon
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptySearchResult() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🔍", style = MaterialTheme.typography.displayLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "No artists found",
            style = MaterialTheme.typography.headlineSmall,
            color = TextPrimary,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Try adjusting your filters or search with different keywords",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}

@Composable
private fun Padding(
    horizontal: androidx.compose.ui.unit.Dp,
    vertical: androidx.compose.ui.unit.Dp,
    content: @Composable () -> Unit
) {
    Box(modifier = Modifier.padding(horizontal = horizontal, vertical = vertical)) {
        content()
    }
}
