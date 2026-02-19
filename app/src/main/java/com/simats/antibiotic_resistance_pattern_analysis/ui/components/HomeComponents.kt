package com.simats.antibiotic_resistance_pattern_analysis.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Alignment
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Surface
import androidx.compose.material.icons.automirrored.filled.Assignment

@Composable
fun ActionButton(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2065D2))
    ) {
        Text(text = label, fontSize = 18.sp, color = Color.White)
    }
}

@Composable
fun QuickAccessRow() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickAccessCard("All Sample Tests", modifier = Modifier.weight(1f))
            QuickAccessCard("Execute Tests", modifier = Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickAccessCard("Results", modifier = Modifier.weight(1f))
            QuickAccessCard("Antibiotic Guidance", modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun QuickAccessCard(
    title: String,
    subtitle: String? = null,
    containerColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1E293B))
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = subtitle, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun WelcomeCard() {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.Transparent,
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .background(Brush.verticalGradient(listOf(Color(0xFF2065D2), Color(0xFF3777E5))))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Welcome Back!", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Timeline, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Doctor", color = Color.White)
                    }
                }
                Surface(shape = RoundedCornerShape(12.dp), color = Color(0x333777E5)) {
                    Icon(Icons.Filled.Settings, contentDescription = null, tint = Color.White, modifier = Modifier.padding(8.dp))
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                Column {
                    Text(text = "24", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(text = "Total Tests", color = Color.White)
                }
                Column {
                    Text(text = "8", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(text = "This Week", color = Color.White)
                }
            }
        }
    }
}

@Composable
fun FeatureGrid(
    onNewPatient: () -> Unit,
    onViewResults: () -> Unit,
    onGuide: () -> Unit,
    onHistory: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            FeatureCard("New Patient", "Register new patient", modifier = Modifier.weight(1f), onClick = onNewPatient)
            FeatureCard("View Results", "Check test results", modifier = Modifier.weight(1f), onClick = onViewResults)
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            FeatureCard("Treatment Guide", "Treatment protocols", modifier = Modifier.weight(1f), onClick = onGuide)
            FeatureCard("Patient History", "View patient records", modifier = Modifier.weight(1f), onClick = onHistory)
        }
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 6.dp,
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1E293B))
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = subtitle, color = Color.Gray, fontSize = 12.sp)
        }
    }
}

@Composable
fun QuickAccessList() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.Transparent,
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(Brush.verticalGradient(listOf(Color(0xFF7C3AED), Color(0xFF9333EA))))
                    .padding(16.dp)
            ) {
                Text(text = "All Screens Navigator", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                Text(text = "Browse all 40+ screens", color = Color.White, fontSize = 12.sp)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        QuickAccessCard("Bacteria Database")
        Spacer(modifier = Modifier.height(12.dp))
        QuickAccessCard(
            title = "Antibiotic Selection",
            subtitle = "Browse available antibiotics",
            containerColor = Color(0xFFFFEEF5)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFFFFF3E0),
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Antibiotic Concerns & Help", color = Color(0xFF1E293B), fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(text = "Allergies, side effects, alternatives", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun BottomNavigationBar(selected: Int, onSelect: (Int) -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = selected == 0,
            onClick = { onSelect(0) },
            icon = { Icon(Icons.Filled.Home, contentDescription = null) },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = selected == 1,
            onClick = { onSelect(1) },
            icon = { Icon(Icons.Filled.Science, contentDescription = null) },
            label = { Text("Tests") }
        )
        NavigationBarItem(
            selected = selected == 2,
            onClick = { onSelect(2) },
            icon = { Icon(Icons.AutoMirrored.Filled.Assignment, contentDescription = null) },
            label = { Text("Reports") }
        )
        NavigationBarItem(
            selected = selected == 3,
            onClick = { onSelect(3) },
            icon = { Icon(Icons.Filled.Person, contentDescription = null) },
            label = { Text("Profile") }
        )
    }
}
