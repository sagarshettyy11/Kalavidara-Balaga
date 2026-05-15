package com.kalavidarabalaga.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kalavidarabalaga.data.db.entities.Artist
import com.kalavidarabalaga.ui.theme.*
import com.kalavidarabalaga.ui.viewmodel.ArtistViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userRole: String,
    onArtistClick: (Long) -> Unit,
    onSearchClick: () -> Unit,
    onAddArtistClick: () -> Unit,
    onBookingsClick: () -> Unit,
    viewModel: ArtistViewModel = viewModel()
) {
    val artists by viewModel.allArtists.collectAsStateWithLifecycle()
    val isArtist = userRole == "ARTIST"

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(DeepSaffron, Saffron)))
            ) {
                Column(modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 48.dp, bottom = 20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = if (isArtist) "Artist Dashboard" else "Find Folk Artists",
                                style = MaterialTheme.typography.headlineMedium,
                                color = White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Kalavidara Balaga",
                                style = MaterialTheme.typography.bodyMedium,
                                color = White.copy(0.8f)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (!isArtist) {
                                IconButton(
                                    onClick = onBookingsClick,
                                    modifier = Modifier
                                        .size(40.dp)
                                        .background(White.copy(0.2f), CircleShape)
                                ) {
                                    Icon(Icons.Default.BookOnline, contentDescription = "Bookings", tint = White)
                                }
                            }
                            if (isArtist) {
                                IconButton(
                                    onClick = onAddArtistClick,
                                    modifier = Modifier
                                        .size(40.dp)
                                        .background(White.copy(0.2f), CircleShape)
                                ) {
                                    Icon(Icons.Default.Add, contentDescription = "Add Profile", tint = White)
                                }
                            }
                        }
                    }
                }
            }
        },
        floatingActionButton = {
            if (!isArtist) {
                ExtendedFloatingActionButton(
                    onClick = onSearchClick,
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    text = { Text("Search Artists") },
                    containerColor = Saffron,
                    contentColor = White
                )
            } else {
                FloatingActionButton(
                    onClick = onAddArtistClick,
                    containerColor = Saffron,
                    contentColor = White
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Profile")
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(NeutralLight)
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            item {
                SearchBar(onSearchClick = onSearchClick)
            }
            item {
                StatsSection(artists = artists)
            }
            item {
                ArtFormFilterRow(artists = artists, onArtistClick = onArtistClick)
            }
            item {
                SectionHeader(title = "Featured Artists", subtitle = "Top performers near you")
            }
            items(artists.filter { it.isVerified }.take(3)) { artist ->
                FeaturedArtistCard(artist = artist, onClick = { onArtistClick(artist.id) })
            }
            item {
                SectionHeader(title = "All Artists", subtitle = "${artists.size} troupes available")
            }
            items(artists) { artist ->
                ArtistListCard(artist = artist, onClick = { onArtistClick(artist.id) })
            }
        }
    }
}

@Composable
private fun SearchBar(onSearchClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable(onClick = onSearchClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Search, contentDescription = null, tint = Saffron)
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                "Search by district, art form...",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun StatsSection(artists: List<Artist>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(
            modifier = Modifier.weight(1f),
            value = "${artists.size}",
            label = "Artists",
            emoji = "🎭",
            color = Saffron
        )
        StatCard(
            modifier = Modifier.weight(1f),
            value = "${artists.distinctBy { it.artForm }.size}",
            label = "Art Forms",
            emoji = "🥁",
            color = DeepMaroon
        )
        StatCard(
            modifier = Modifier.weight(1f),
            value = "${artists.distinctBy { it.district }.size}",
            label = "Districts",
            emoji = "📍",
            color = TealGreen
        )
    }
}

@Composable
private fun StatCard(
    modifier: Modifier,
    value: String,
    label: String,
    emoji: String,
    color: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 24.sp)
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = color,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun ArtFormFilterRow(artists: List<Artist>, onArtistClick: (Long) -> Unit) {
    val artForms = artists.map { it.artForm }.distinct()
    Column {
        SectionHeader(title = "Browse by Art Form", subtitle = "")
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(artForms) { artForm ->
                ArtFormChip(artForm = artForm)
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun ArtFormChip(artForm: String) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PaleSaffron),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "🎵", fontSize = 16.sp)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = artForm,
                style = MaterialTheme.typography.labelLarge,
                color = DeepSaffron,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = TextPrimary,
            fontWeight = FontWeight.Bold
        )
        if (subtitle.isNotEmpty()) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun FeaturedArtistCard(artist: Artist, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(PaleSaffron, White)))
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Brush.linearGradient(listOf(Saffron, GoldenYellow))),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = artFormEmoji(artist.artForm), fontSize = 36.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = artist.troupeName,
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        if (artist.isVerified) {
                            Icon(
                                Icons.Default.Verified,
                                contentDescription = "Verified",
                                tint = TealGreen,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Text(
                        text = artist.artForm,
                        style = MaterialTheme.typography.labelLarge,
                        color = Saffron,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(14.dp))
                        Text(" ${artist.district}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Spacer(modifier = Modifier.width(12.dp))
                        Icon(Icons.Default.Group, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(14.dp))
                        Text(" ${artist.groupSize} artists", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RatingBadge(rating = artist.rating)
                        Text(
                            text = "₹${artist.pricingHalfDay.formatPrice()}+",
                            style = MaterialTheme.typography.titleMedium,
                            color = TealGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ArtistListCard(artist: Artist, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(3.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Brush.linearGradient(listOf(LightSaffron, GoldenYellow))),
                contentAlignment = Alignment.Center
            ) {
                Text(text = artFormEmoji(artist.artForm), fontSize = 26.sp)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = artist.troupeName,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )
                    if (artist.isVerified) {
                        Icon(Icons.Default.Verified, contentDescription = null, tint = TealGreen, modifier = Modifier.size(16.dp))
                    }
                }
                Text(
                    text = "${artist.artForm} • ${artist.district}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RatingBadge(rating = artist.rating, small = true)
                    Text(
                        text = "₹${artist.pricingHalfDay.formatPrice()}",
                        style = MaterialTheme.typography.labelLarge,
                        color = TealGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextSecondary)
        }
    }
}

@Composable
fun RatingBadge(rating: Float, small: Boolean = false) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(GoldenYellow.copy(alpha = 0.15f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Icon(
            Icons.Default.Star,
            contentDescription = null,
            tint = GoldenYellow,
            modifier = Modifier.size(if (small) 12.dp else 16.dp)
        )
        Spacer(modifier = Modifier.width(2.dp))
        Text(
            text = String.format("%.1f", rating),
            style = if (small) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
            color = DarkGold,
            fontWeight = FontWeight.Bold
        )
    }
}

fun artFormEmoji(artForm: String): String = when {
    artForm.contains("Dollu", ignoreCase = true) -> "🥁"
    artForm.contains("Yaksha", ignoreCase = true) -> "🎭"
    artForm.contains("Gorava", ignoreCase = true) -> "⚔️"
    artForm.contains("Pooja", ignoreCase = true) -> "🙏"
    artForm.contains("Veeragase", ignoreCase = true) -> "🦚"
    artForm.contains("Lambani", ignoreCase = true) -> "🌺"
    else -> "🎵"
}

fun Int.formatPrice(): String {
    return if (this >= 1000) "${this / 1000}K" else this.toString()
}
