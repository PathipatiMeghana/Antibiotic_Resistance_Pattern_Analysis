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
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.material3.NavigationBarItemDefaults

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabTechnicianHomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2065D2))
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = Color.White) {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text("Home") },
                        selected = true,
                        onClick = { /* Already on Home */ },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF2065D2),
                            selectedTextColor = Color(0xFF2065D2),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color.White
                        )
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.ListAlt, contentDescription = "Tests") },
                        label = { Text("Tests") },
                        selected = false,
                        onClick = { navController.navigate("tests") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF2065D2),
                            selectedTextColor = Color(0xFF2065D2),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color.White
                        )
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Folder, contentDescription = "Records") },
                        label = { Text("Records") },
                        selected = false,
                        onClick = { navController.navigate("records") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF2065D2),
                            selectedTextColor = Color(0xFF2065D2),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color.White
                        )
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                        label = { Text("Profile") },
                        selected = false,
                        onClick = { navController.navigate("profile") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF2065D2),
                            selectedTextColor = Color(0xFF2065D2),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color.White
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .background(Color(0xFFF0F4FC))
                .padding(16.dp)
        ) {
            LabTechnicianWelcomeCard()
            Spacer(modifier = Modifier.height(16.dp))
            LabTechnicianActionGrid(navController)
            Spacer(modifier = Modifier.height(16.dp))
            QuickAccessList(navController)
        }
    }
}

@Composable
fun LabTechnicianWelcomeCard() {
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
                Icon(Icons.Default.Person, contentDescription = "Lab Technician", tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Lab Technician", color = Color.White, fontSize = 14.sp)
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
fun LabTechnicianActionGrid(navController: NavController) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            ActionCard(navController, "New Sample", "Register sample", Icons.Default.Science, "sample_info", Modifier.weight(1f))
            Spacer(modifier = Modifier.width(16.dp))
            ActionCard(navController, "Bacteria ID", "Identify bacteria", Icons.Default.BugReport, "bacteria_database", Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            ActionCard(navController, "AST Testing", "Antibiotic sensitivity", Icons.Default.AddCircleOutline, "antibiotic_testing", Modifier.weight(1f))
            Spacer(modifier = Modifier.width(16.dp))
            ActionCard(navController, "Recent Tests", "View recent runs", Icons.Default.History, "tests", Modifier.weight(1f))
        }
    }
}
