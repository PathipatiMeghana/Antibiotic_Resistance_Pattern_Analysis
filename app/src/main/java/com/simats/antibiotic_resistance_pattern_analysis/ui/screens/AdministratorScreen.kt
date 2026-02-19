package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Summarize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdministratorScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2065D2)
                )
            )
        },
        bottomBar = { AdminBottomNavigationBar(navController = navController) }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .background(Color(0xFFF0F4FC))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            AdminWelcomeCard()
            Spacer(modifier = Modifier.height(16.dp))
            AdminMenu(navController = navController)
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                "Quick Access",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(16.dp))
            QuickAccessMenu(navController)
        }
    }
}

@Composable
private fun AdminWelcomeCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2065D2)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Welcome Back!", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Settings",
                    tint = Color.White
                )
            }
            Text("Administrator", color = Color.White, fontSize = 16.sp)
            Text("Ready to analyze antibiotic resistance patterns", color = Color.White, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("24", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Total Tests", color = Color.White, fontSize = 14.sp)
                }
                Column {
                    Text("8", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("This Week", color = Color.White, fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun AdminMenu(navController: NavController) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            AdminMenuItem(
                icon = Icons.Filled.BarChart,
                title = "Dashboard",
                subtitle = "System overview",
                onClick = { navController.navigate("dashboard") },
                modifier = Modifier.weight(1f),
                iconTint = Color(0xFF2962FF),
                iconBackgroundColor = Color(0xFFE3F2FD)
            )
            Spacer(modifier = Modifier.width(16.dp))
            AdminMenuItem(
                icon = Icons.Filled.Analytics,
                title = "Analytics",
                subtitle = "Resistance patterns",
                onClick = { navController.navigate("advanced_analytics") },
                modifier = Modifier.weight(1f),
                iconTint = Color(0xFF9C27B0),
                iconBackgroundColor = Color(0xFFF3E5F5)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            AdminMenuItem(
                icon = Icons.Filled.Schedule,
                title = "Reports",
                subtitle = "Generate reports",
                onClick = { navController.navigate("generate_report") },
                modifier = Modifier.weight(1f),
                iconTint = Color(0xFF4CAF50),
                iconBackgroundColor = Color(0xFFE8F5E9)
            )
            Spacer(modifier = Modifier.width(16.dp))
            AdminMenuItem(
                icon = Icons.Filled.Summarize,
                title = "All Data",
                subtitle = "Browse all records",
                onClick = { navController.navigate("all_data") },
                modifier = Modifier.weight(1f),
                iconTint = Color(0xFFFF9800),
                iconBackgroundColor = Color(0xFFFFF3E0)
            )
        }
    }
}

@Composable
fun AdminMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconTint: Color,
    iconBackgroundColor: Color
) {
    Card(modifier = modifier.clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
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
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Text(subtitle, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun QuickAccessMenu(navController: NavController) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        QuickAccessItem(
            icon = Icons.Default.Menu,
            title = "All Screens Navigator",
            subtitle = "Browse all 40+ screens",
            onClick = { navController.navigate("all_screens_navigator") },
            cardColor = Color(0xFF6200EE),
            contentColor = Color.White,
            iconTint = Color.White
        )
        QuickAccessItem(
            icon = Icons.Filled.BugReport,
            title = "Bacteria Database",
            subtitle = "Search & select bacteria",
            onClick = { navController.navigate("bacteria_database") },
            iconTint = Color(0xFF2DBA63)
        )
        QuickAccessItem(
            icon = Icons.Filled.Science,
            title = "Antibiotic Selection",
            subtitle = "Browse available antibiotics",
            onClick = { navController.navigate("antibiotic_selection") },
            iconTint = Color(0xFFE91E63)
        )
        QuickAccessItem(
            icon = Icons.Filled.Info,
            title = "Antibiotic Concerns & Help",
            subtitle = "Allergies, side effects, alternatives",
            onClick = { navController.navigate("antibiotic_concerns_help") },
            cardColor = Color(0xFFFFECB3),
            contentColor = Color.Black,
            iconTint = Color(0xFFFFA000),
            subtitleColor = Color(0xFFD50000)
        )
    }
}


@Composable
fun QuickAccessItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    cardColor: Color = Color.White,
    contentColor: Color = Color.Black,
    iconTint: Color? = null,
    subtitleColor: Color? = null
) {
    val resolvedIconTint = iconTint ?: if (cardColor != Color.White) contentColor else Color(0xFF2065D2)
    val resolvedSubtitleColor = subtitleColor ?: contentColor.copy(alpha = 0.7f)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = resolvedIconTint,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = contentColor)
                Text(subtitle, fontSize = 12.sp, color = resolvedSubtitleColor)
            }
        }
    }
}

sealed class AdminBottomNavItem(val route: String, val icon: ImageVector, val title: String) {
    object Home : AdminBottomNavItem("administrator_home", Icons.Default.Home, "Home")
    object Tests : AdminBottomNavItem("test_results", Icons.Filled.Science, "Tests")
    object Records : AdminBottomNavItem("all_data", Icons.Filled.Summarize, "Records")
    object Profile : AdminBottomNavItem("profile", Icons.Default.Person, "Profile")
}

@Composable
private fun AdminBottomNavigationBar(navController: NavController) {
    val items = listOf(
        AdminBottomNavItem.Home,
        AdminBottomNavItem.Tests,
        AdminBottomNavItem.Records,
        AdminBottomNavItem.Profile
    )
    NavigationBar(containerColor = Color.White) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title, fontSize = 12.sp) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        navController.graph.startDestinationRoute?.let { route ->
                            popUpTo(route) {
                                saveState = true
                            }
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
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
