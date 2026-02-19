package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AntibioticConcernsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Antibiotic Concerns", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2065D2)
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color(0xFFF0F4FC))
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            NeedHelpCard()
            ConcernItem(icon = Icons.Default.SentimentDissatisfied, title = "Not Responding to Treatment", subtitle = "Tap for guidance", onClick = {}, iconTint = Color(0xFFFFA000), iconBackgroundColor = Color(0xFFFFECB3))
            ConcernItem(icon = Icons.Default.Warning, title = "Fear of Side Effects", subtitle = "Tap for guidance", onClick = {}, iconTint = Color(0xFFFFC107), iconBackgroundColor = Color(0xFFFFF8E1))
            ConcernItem(icon = Icons.Default.SentimentVeryDissatisfied, title = "Fear of Taking Antibiotics", subtitle = "Tap for guidance", onClick = {}, iconTint = Color(0xFF4CAF50), iconBackgroundColor = Color(0xFFE8F5E9))
            ConcernItem(icon = Icons.Default.Report, title = "Skin Allergies & Rashes", subtitle = "Tap for guidance", onClick = {}, iconTint = Color(0xFFE91E63), iconBackgroundColor = Color(0xFFFCE4EC))
            ConcernItem(icon = Icons.Default.Description, title = "Alternative Treatments", subtitle = "Tap for guidance", onClick = {}, iconTint = Color(0xFF2196F3), iconBackgroundColor = Color(0xFFE3F2FD))
            ConcernItem(icon = Icons.AutoMirrored.Filled.Article, title = "Treatment Protocols", subtitle = "Tap for guidance", onClick = {}, iconTint = Color(0xFF9C27B0), iconBackgroundColor = Color(0xFFF3E5F5))
            EmergencyContactCard()
        }
    }
}

@Composable
private fun NeedHelpCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Need Help?",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "If you have concerns about antibiotic treatment, select your concern below for guidance and next steps.",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
private fun ConcernItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    iconTint: Color,
    iconBackgroundColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(iconBackgroundColor, shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Text(subtitle, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
private fun EmergencyContactCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(color = Color(0xFF2065D2), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.ReportProblem, contentDescription = "Emergency", tint = Color.White, modifier = Modifier.size(24.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "Emergency Contact",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF2065D2)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "If experiencing severe allergic reaction (difficulty breathing, swelling, rash), seek immediate medical attention.",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { /* TODO: Handle emergency guidelines navigation */ },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2065D2))
            ) {
                Text("Emergency Guidelines", color = Color.White)
            }
        }
    }
}
