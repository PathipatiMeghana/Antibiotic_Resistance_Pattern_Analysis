package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DoctorHomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF0F4FC))
            .padding(16.dp)
    ) {
        WelcomeCard()
        Spacer(modifier = Modifier.height(16.dp))
        ActionGrid(navController)
        Spacer(modifier = Modifier.height(16.dp))
        QuickAccessList(navController)
    }
}

@Composable
fun WelcomeCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2065D2)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("Welcome Back!", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, contentDescription = "Doctor", tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Doctor", color = Color.White, fontSize = 14.sp)
            }
            Text("Ready to analyze antibiotic resistance patterns", color = Color.White, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("24", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Total Tests", color = Color.White, fontSize = 14.sp)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("8", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("This Week", color = Color.White, fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun ActionGrid(navController: NavController) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            ActionCard(navController, "New Patient", "Register new patient", Icons.Default.AddCircleOutline, "personal_info", Modifier.weight(1f))
            Spacer(modifier = Modifier.width(16.dp))
            ActionCard(navController, "View Results", "Check test results", Icons.Default.BarChart, "tests", Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            ActionCard(navController, "Treatment Guide", "Treatment protocols", Icons.Default.HelpOutline, "home", Modifier.weight(1f))
            Spacer(modifier = Modifier.width(16.dp))
            ActionCard(navController, "Patient History", "View patient records", Icons.Default.History, "records", Modifier.weight(1f))
        }
    }
}
