package com.kalavidarabalaga.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kalavidarabalaga.ui.theme.*

@Composable
fun RoleSelectionScreen(onRoleSelected: (String) -> Unit) {
    var selectedRole by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(colors = listOf(PaleSaffron, NeutralLight))
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            Text(
                text = "Welcome to\nKalavidara Balaga",
                style = MaterialTheme.typography.displayMedium,
                color = DeepSaffron,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "How would you like to use this platform?",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(48.dp))

            RoleCard(
                emoji = "🥁",
                title = "I'm a Folk Artist",
                subtitle = "Register your troupe and get booked",
                description = "Build your performance profile, showcase your portfolio, and receive booking inquiries from event managers across Karnataka.",
                isSelected = selectedRole == "ARTIST",
                gradient = listOf(DeepSaffron, Saffron),
                onClick = { selectedRole = "ARTIST" }
            )

            Spacer(modifier = Modifier.height(20.dp))

            RoleCard(
                emoji = "🎪",
                title = "I'm an Event Manager",
                subtitle = "Find and book authentic folk artists",
                description = "Search thousands of verified folk artists by district, art form, and budget. Connect directly and book with a single tap.",
                isSelected = selectedRole == "EVENT_MANAGER",
                gradient = listOf(DeepMaroon, Maroon),
                onClick = { selectedRole = "EVENT_MANAGER" }
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { if (selectedRole.isNotEmpty()) onRoleSelected(selectedRole) },
                enabled = selectedRole.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Saffron)
            ) {
                Text(
                    "Continue",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RoleCard(
    emoji: String,
    title: String,
    subtitle: String,
    description: String,
    isSelected: Boolean,
    gradient: List<androidx.compose.ui.graphics.Color>,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.02f else 1f,
        animationSpec = spring(dampingRatio = 0.7f),
        label = "scale"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .then(
                if (isSelected) Modifier.border(
                    3.dp,
                    gradient[0],
                    RoundedCornerShape(20.dp)
                ) else Modifier
            ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(if (isSelected) 12.dp else 4.dp),
        colors = CardDefaults.cardColors(containerColor = if (isSelected) PaleSaffron else White)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Brush.linearGradient(gradient)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 32.sp)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = if (isSelected) gradient[0] else TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isSelected) gradient[1] else TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    lineHeight = 18.sp
                )
            }
        }
    }
}
