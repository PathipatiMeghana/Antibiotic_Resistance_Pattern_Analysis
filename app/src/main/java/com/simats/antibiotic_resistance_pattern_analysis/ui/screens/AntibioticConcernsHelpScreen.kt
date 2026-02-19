package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.ContactSupport
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
fun AntibioticConcernsHelpScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Antibiotic Concerns", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2065D2))
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF0F4FC))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            HelpCard()
            Spacer(modifier = Modifier.height(16.dp))
            ConcernItem(icon = Icons.Outlined.Security, title = "Not Responding to Treatment", iconTint = Color(0xFFFFA000)) {}
            Spacer(modifier = Modifier.height(8.dp))
            ConcernItem(icon = Icons.Outlined.Warning, title = "Fear of Side Effects", iconTint = Color(0xFFFFC107)) {}
            Spacer(modifier = Modifier.height(8.dp))
            ConcernItem(icon = Icons.Outlined.VerifiedUser, title = "Fear of Taking Antibiotics", iconTint = Color(0xFF4CAF50)) {}
            Spacer(modifier = Modifier.height(8.dp))
            ConcernItem(icon = Icons.Outlined.Warning, title = "Skin Allergies & Rashes", iconTint = Color(0xFFE91E63)) {}
            Spacer(modifier = Modifier.height(8.dp))
            ConcernItem(icon = Icons.Outlined.Description, title = "Alternative Treatments", iconTint = Color(0xFF2196F3)) {}
            Spacer(modifier = Modifier.height(8.dp))
            ConcernItem(icon = Icons.Outlined.Assignment, title = "Treatment Protocols", iconTint = Color(0xFF2196F3)) {}
            Spacer(modifier = Modifier.height(16.dp))
            EmergencyCard(navController = navController)
        }
    }
}

@Composable
fun HelpCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Need Help?", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "If you have concerns about antibiotic treatment, select your concern below for guidance and next steps.",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun ConcernItem(icon: ImageVector, title: String, iconTint: Color, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconTint,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Text(text = "Tap for guidance", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun EmergencyCard(navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
        border = BorderStroke(1.dp, Color.Red)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.ContactSupport,
                    contentDescription = "Emergency Contact",
                    tint = Color.Red,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Emergency Contact", fontWeight = FontWeight.Bold, color = Color.Red, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "If experiencing severe allergic reaction (difficulty breathing, swelling, rash), seek immediate medical attention.",
                fontSize = 14.sp,
                color = Color.DarkGray
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { navController.navigate("emergency_guidelines") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Emergency Guidelines", color = Color.White)
            }
        }
    }
}
