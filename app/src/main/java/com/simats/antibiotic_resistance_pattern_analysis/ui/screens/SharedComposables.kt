package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ActionCard(navController: NavController, title: String, subtitle: String, icon: ImageVector, route: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.clickable { if (route.isNotEmpty()) navController.navigate(route) },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = title, tint = Color(0xFF2065D2), modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Text(subtitle, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun QuickAccessList(navController: NavController) {
    Column {
        Text("Quick Access", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp), color = Color.Black)
        QuickAccessCard(navController, "All Screens Navigator", "Browse all 40+ screens", Icons.Default.Menu, "", Color(0xFF6A11CB), textColor = Color.White)
        Spacer(modifier = Modifier.height(8.dp))
        QuickAccessCard(navController, "Bacteria Database", "Search & select bacteria", Icons.Default.Science, "bacteria_database")
        Spacer(modifier = Modifier.height(8.dp))
        QuickAccessCard(navController, "Antibiotic Selection", "Browse available antibiotics", Icons.Default.Biotech, "select_antibiotics")
        Spacer(modifier = Modifier.height(8.dp))
        QuickAccessCard(navController, "Antibiotic Concerns & Help", "Allergies, side effects, alternatives", Icons.Default.Info, "antibiotic_concerns_help", cardColor = Color(0xFFFFECB3), iconColor = Color(0xFFFFA000), subtitleColor = Color(0xFFD50000))

    }
}

@Composable
fun QuickAccessCard(navController: NavController, title: String, subtitle: String, icon: ImageVector, route: String, cardColor: Color = Color.White, iconColor: Color = Color(0xFF2065D2), textColor: Color = Color.Black, subtitleColor: Color? = null) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { if (route.isNotEmpty()) navController.navigate(route) },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        val resolvedSubtitleColor = subtitleColor ?: if (textColor == Color.White) Color.White.copy(alpha = 0.8f) else Color.Gray

        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = title, tint = if (textColor == Color.White) Color.White else iconColor, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = textColor)
                Text(subtitle, fontSize = 12.sp, color = resolvedSubtitleColor)
            }
        }
    }
}
