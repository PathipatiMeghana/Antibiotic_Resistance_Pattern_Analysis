package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF0F4FC))
            .padding(16.dp)
    ) {
        ProfileHeader(navController = navController)
        Spacer(modifier = Modifier.height(16.dp))
        CurrentRole(navController = navController)
        Spacer(modifier = Modifier.height(16.dp))
        UserStats()
        Spacer(modifier = Modifier.height(16.dp))
        SettingsSection(navController = navController)
        Spacer(modifier = Modifier.height(16.dp))
        LogoutButton(navController = navController)
    }
}

@Composable
fun ProfileHeader(navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF2065D2)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("DR", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Dr. Robert Chen", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text("Microbiologist", fontSize = 14.sp, color = Color.Gray)
                    Text("ML-2024-1234", fontSize = 12.sp, color = Color.Gray)
                }
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = { navController.navigate("edit_profile") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2065D2))
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.White)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Edit")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            ProfileInfoRow(icon = Icons.Default.Email, text = "robert.chen@hospital.com")
            ProfileInfoRow(icon = Icons.Default.Phone, text = "+1 (555) 123-4567")
            ProfileInfoRow(icon = Icons.Default.LocalHospital, text = "City General Hospital - Microbiology Lab")
        }
    }
}

@Composable
fun ProfileInfoRow(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(text, fontSize = 14.sp, color = Color.Black)
    }
}

@Composable
fun CurrentRole(navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AccountCircle, contentDescription = "Role", tint = Color(0xFF2065D2))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("Current Role", fontSize = 14.sp, color = Color.Gray)
                Text("Lab Technician", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            }
            Spacer(modifier = Modifier.weight(1f))
            TextButton(onClick = { navController.navigate("switch_role") }) {
                Text("Switch", color = Color(0xFF2065D2))
                Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, contentDescription = "Switch Role", tint = Color(0xFF2065D2), modifier = Modifier.size(16.dp))
            }
        }
    }
}

@Composable
fun UserStats() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
        StatCard("Total Tests", "156")
        StatCard("Accuracy", "94%")
        StatCard("Experience", "2.5y")
    }
}

@Composable
fun StatCard(title: String, value: String) {
    Card(
        modifier = Modifier.width(100.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(title, fontSize = 12.sp, color = Color.Gray)
            Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2065D2))
        }
    }
}

@Composable
fun SettingsSection(navController: NavController) {
    Column {
        SettingsCategory(title = "Account Settings")
        SettingItem(icon = Icons.Default.Edit, text = "Edit Profile", onClick = { navController.navigate("edit_profile") })
        SettingItem(icon = Icons.Default.Lock, text = "Change Password", onClick = { navController.navigate("change_password") })
        SettingItem(icon = Icons.Default.SwapHoriz, text = "Switch Role", onClick = { navController.navigate("switch_role") })
        SettingItem(icon = Icons.Default.Notifications, text = "Notification Preferences", onClick = { navController.navigate("notification_preferences") })

        Spacer(modifier = Modifier.height(16.dp))

        SettingsCategory(title = "Security & Privacy")
        SettingItem(icon = Icons.Default.Policy, text = "Privacy Settings", onClick = { navController.navigate("privacy_settings") })
        SettingItem(icon = Icons.Default.Security, text = "Data Management", onClick = { navController.navigate("data_management") })
        SettingItem(icon = Icons.Default.VpnKey, text = "Security Log", onClick = { navController.navigate("security_log") })

        Spacer(modifier = Modifier.height(16.dp))

        SettingsCategory(title = "Support")
        SettingItem(icon = Icons.Default.HelpOutline, text = "Help Center", onClick = { navController.navigate("help_center") })
        SettingItem(icon = Icons.Default.Phone, text = "Contact Support", onClick = { navController.navigate("contact_support") })
        SettingItem(icon = Icons.Default.Info, text = "About App", onClick = { navController.navigate("about_app") })

        Spacer(modifier = Modifier.height(16.dp))

        SettingsCategory(title = "Patient Resources")
        SettingItem(icon = Icons.Default.Info, text = "Patient Education Guide", onClick = { navController.navigate("patient_education_guide") })
        SettingItem(icon = Icons.Default.Shield, text = "Antibiotic Concerns Help", onClick = { navController.navigate("antibiotic_concerns_help") })
        SettingItem(icon = Icons.Default.HelpOutline, text = "Emergency Guidelines", onClick = { navController.navigate("emergency_guidelines") })
    }
}

@Composable
fun SettingsCategory(title: String) {
    Text(
        text = title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Black,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
fun SettingItem(icon: ImageVector, text: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = Color.Gray)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text, fontSize = 14.sp, color = Color.Black)
            Spacer(modifier = Modifier.weight(1f))
            Icon(Icons.Default.ArrowForwardIos, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun LogoutButton(navController: NavController) {
    Button(
        onClick = { navController.navigate("login") { popUpTo(0) } },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFE8E8))
    ) {
        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Logout", tint = Color.Red)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Logout", color = Color.Red, fontSize = 16.sp)
    }
}
