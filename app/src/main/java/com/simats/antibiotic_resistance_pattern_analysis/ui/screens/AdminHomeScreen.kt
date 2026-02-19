package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.simats.antibiotic_resistance_pattern_analysis.ui.theme.Antibiotic_Resistance_Pattern_AnalysisTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminHomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home", color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2F80ED))
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = Color.White,
                contentColor = Color(0xFF2F80ED)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    BottomNavigationItem(icon = Icons.Default.Home, label = "Home", selected = true)
                    BottomNavigationItem(icon = Icons.Outlined.Science, label = "Tests")
                    BottomNavigationItem(icon = Icons.Outlined.Description, label = "Records")
                    BottomNavigationItem(icon = Icons.Outlined.Person, label = "Profile")
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF0F2F5))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Welcome Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF2F80ED))
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Welcome Back!", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = Color.White,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f))
                                .padding(8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, contentDescription = "User", tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("User", color = Color.White, fontSize = 14.sp)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Ready to analyze antibiotic resistance patterns", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("24", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Total Tests", color = Color.White.copy(alpha = 0.8f))
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("8", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("This Week", color = Color.White.copy(alpha = 0.8f))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Grid Cards
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ActionCard(icon = Icons.Default.AddCircleOutline, title = "New Test", subtitle = "Start antibiotic sensitivity test", color = Color(0xFF2F80ED), modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.width(16.dp))
                ActionCard(icon = Icons.Default.History, title = "Recent Runs", subtitle = "View recent test runs", color = Color(0xFF9B51E0), modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ActionCard(icon = Icons.Default.Analytics, title = "Analysis", subtitle = "View resistance patterns", color = Color(0xFF27AE60), modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.width(16.dp))
                ActionCard(icon = Icons.Default.Dashboard, title = "Dashboard", subtitle = "View full dashboard", color = Color(0xFFF2994A), modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Quick Access
            Text("Quick Access", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(16.dp))

            QuickAccessCard(
                icon = Icons.Default.Menu,
                title = "All Screens Navigator",
                subtitle = "Browse all 40+ screens",
                brush = Brush.horizontalGradient(colors = listOf(Color(0xFF9B51E0), Color(0xFF2F80ED))),
                iconBgColor = Color.White.copy(alpha = 0.2f),
                textColor = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))
            QuickAccessCard(icon = Icons.Outlined.Biotech, title = "Bacteria Database", subtitle = "Search & select bacteria")
            Spacer(modifier = Modifier.height(16.dp))
            QuickAccessCard(icon = Icons.Outlined.Science, title = "Antibiotic Selection", subtitle = "Browse available antibiotics")
            Spacer(modifier = Modifier.height(16.dp))
            QuickAccessCard(
                icon = Icons.Outlined.HelpOutline,
                title = "Antibiotic Concerns & Help",
                subtitle = "Allergies, side effects, alternatives",
                containerColor = Color(0xFFFFF4E5),
                titleColor = Color.Black,
                subtitleColor = Color.Red
            )
        }
    }
}

@Composable
fun BottomNavigationItem(icon: ImageVector, label: String, selected: Boolean = false) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(imageVector = icon, contentDescription = label, tint = if (selected) Color(0xFF2F80ED) else Color.Gray)
        Text(label, color = if (selected) Color(0xFF2F80ED) else Color.Gray, fontSize = 12.sp)
    }
}

@Composable
fun ActionCard(icon: ImageVector, title: String, subtitle: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = color,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.1f))
                    .padding(8.dp)
                    .size(24.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(subtitle, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun QuickAccessCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    brush: Brush? = null,
    containerColor: Color = Color.White,
    iconBgColor: Color = Color.LightGray.copy(alpha = 0.3f),
    textColor: Color = Color.Black,
    titleColor: Color = textColor,
    subtitleColor: Color = Color.Gray
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .then(brush?.let { Modifier.background(it) } ?: Modifier),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = brush?.let { Color.Transparent } ?: containerColor
        ),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = textColor,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(iconBgColor)
                    .padding(8.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, color = titleColor, fontSize = 16.sp)
                Text(subtitle, color = subtitleColor, fontSize = 12.sp)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AdminHomeScreenPreview() {
    Antibiotic_Resistance_Pattern_AnalysisTheme {
        AdminHomeScreen(rememberNavController())
    }
}
