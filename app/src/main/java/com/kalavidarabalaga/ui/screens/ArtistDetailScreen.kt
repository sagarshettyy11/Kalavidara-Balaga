package com.kalavidarabalaga.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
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
import androidx.compose.ui.platform.LocalContext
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
fun ArtistDetailScreen(
    artistId: Long,
    onBack: () -> Unit,
    onBookNow: (Long, String) -> Unit,
    viewModel: ArtistViewModel = viewModel()
) {
    val context = LocalContext.current

    LaunchedEffect(artistId) {
        viewModel.loadArtist(artistId)
    }

    val artist by viewModel.selectedArtist.collectAsStateWithLifecycle()

    if (artist == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = Saffron)
        }
        return
    }

    val a = artist!!

    Scaffold(
        bottomBar = {
            Surface(
                shadowElevation = 16.dp,
                color = White
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val intent = Intent(Intent.ACTION_CALL, Uri.parse("tel:${a.phoneNumber}"))
                            context.startActivity(intent)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TealGreen),
                        border = ButtonDefaults.outlinedButtonBorder.copy()
                    ) {
                        Icon(Icons.Default.Call, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Call Directly", fontWeight = FontWeight.SemiBold)
                    }
                    Button(
                        onClick = { onBookNow(a.id, a.troupeName) },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Saffron)
                    ) {
                        Icon(Icons.Default.BookOnline, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Book Now", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(NeutralLight)
                .padding(bottom = paddingValues.calculateBottomPadding()),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item { HeroSection(artist = a, onBack = onBack) }
            item { QuickStatsRow(artist = a) }
            item { BioSection(bio = a.bio) }
            item { InstrumentsSection(instruments = a.instruments) }
            item { PricingSection(artist = a) }
            item { ServiceAreaSection(serviceAreas = a.serviceAreas) }
            item { PortfolioSection() }
            if (a.youtubeLink.isNotEmpty()) {
                item { VideoDemoSection(link = a.youtubeLink, context = context) }
            }
        }
    }
}

@Composable
private fun HeroSection(artist: Artist, onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .background(Brush.verticalGradient(listOf(DeepSaffron, Saffron, GoldenYellow)))
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .padding(top = 44.dp, start = 8.dp)
                .size(40.dp)
                .background(White.copy(alpha = 0.2f), CircleShape)
                .align(Alignment.TopStart)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = White)
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(top = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(White.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center
            ) {
                Text(artFormEmoji(artist.artForm), fontSize = 52.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    artist.troupeName,
                    style = MaterialTheme.typography.headlineMedium,
                    color = White,
                    fontWeight = FontWeight.Bold
                )
                if (artist.isVerified) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.Default.Verified, contentDescription = "Verified", tint = White, modifier = Modifier.size(24.dp))
                }
            }
            Text(
                artist.artForm,
                style = MaterialTheme.typography.titleMedium,
                color = White.copy(alpha = 0.9f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RatingBadge(rating = artist.rating)
                Text("•", color = White.copy(0.7f))
                Text(
                    "${artist.totalBookings} bookings",
                    style = MaterialTheme.typography.labelLarge,
                    color = White.copy(0.9f)
                )
                Text("•", color = White.copy(0.7f))
                Text(
                    "${artist.experienceYears} yrs exp",
                    style = MaterialTheme.typography.labelLarge,
                    color = White.copy(0.9f)
                )
            }
        }
    }
}

@Composable
private fun QuickStatsRow(artist: Artist) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        QuickStat(modifier = Modifier.weight(1f), icon = Icons.Default.LocationOn, label = "District", value = artist.district, color = Saffron)
        QuickStat(modifier = Modifier.weight(1f), icon = Icons.Default.Group, label = "Artists", value = "${artist.groupSize}", color = DeepMaroon)
        QuickStat(modifier = Modifier.weight(1f), icon = Icons.Default.Phone, label = "Contact", value = artist.phoneNumber, color = TealGreen)
    }
}

@Composable
private fun QuickStat(
    modifier: Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    color: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.labelLarge, color = color, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
        }
    }
}

@Composable
private fun BioSection(bio: String) {
    DetailSection(title = "About the Troupe", icon = Icons.Default.Info) {
        Text(
            bio,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            lineHeight = 22.sp
        )
    }
}

@Composable
private fun InstrumentsSection(instruments: String) {
    DetailSection(title = "Instruments & Equipment", icon = Icons.Default.MusicNote) {
        val instrumentList = instruments.split(",").map { it.trim() }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            instrumentList.forEach { instrument ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(Saffron, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(instrument, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                }
            }
        }
    }
}

@Composable
private fun PricingSection(artist: Artist) {
    DetailSection(title = "Pricing", icon = Icons.Default.CurrencyRupee) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PriceCard(modifier = Modifier.weight(1f), label = "Half Day", price = "₹${artist.pricingHalfDay}", color = TealGreen)
            PriceCard(modifier = Modifier.weight(1f), label = "Full Day", price = "₹${artist.pricingFullDay}", color = Saffron)
            PriceCard(modifier = Modifier.weight(1f), label = "Destination", price = "₹${artist.pricingDestination}", color = DeepMaroon)
        }
    }
}

@Composable
private fun PriceCard(modifier: Modifier, label: String, price: String, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
            Spacer(modifier = Modifier.height(4.dp))
            Text(price, style = MaterialTheme.typography.titleMedium, color = color, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ServiceAreaSection(serviceAreas: String) {
    DetailSection(title = "Service Areas", icon = Icons.Default.Map) {
        val areas = serviceAreas.split(",").map { it.trim() }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            areas.forEach { area ->
                AssistChip(
                    onClick = {},
                    label = { Text(area.trim(), style = MaterialTheme.typography.labelMedium) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = PaleSaffron,
                        labelColor = DeepSaffron
                    ),
                    border = null
                )
            }
        }
    }
}

@Composable
private fun PortfolioSection() {
    DetailSection(title = "Portfolio Gallery", icon = Icons.Default.PhotoLibrary) {
        val photos = listOf("🥁", "🎭", "🎵", "🙏", "⚔️", "🌺", "🎪", "🎶", "🎸", "🏆")
        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(photos) { photo ->
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Brush.linearGradient(listOf(LightSaffron, GoldenYellow))),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = photo, fontSize = 36.sp)
                }
            }
        }
    }
}

@Composable
private fun VideoDemoSection(link: String, context: android.content.Context) {
    DetailSection(title = "Video Demo", icon = Icons.Default.PlayCircle) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = NeutralDark)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.PlayCircle, contentDescription = null, tint = GoldenYellow, modifier = Modifier.size(40.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Watch Performance", style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
                    Text("YouTube Demo Video", style = MaterialTheme.typography.bodySmall, color = White.copy(0.7f))
                }
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
                        context.startActivity(intent)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GoldenYellow, contentColor = NeutralDark),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Watch", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun DetailSection(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    content: @Composable () -> Unit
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
