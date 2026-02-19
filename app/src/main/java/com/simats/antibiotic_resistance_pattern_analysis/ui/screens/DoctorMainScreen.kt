package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.NavigationBarItemDefaults

sealed class DoctorScreen(val route: String, val label: String, val icon: ImageVector) {
    object Home : DoctorScreen("doctor_home_content", "Home", Icons.Default.Home)
    object Tests : DoctorScreen("tests_content", "Tests", Icons.Default.ListAlt)
    object Records : DoctorScreen("records_content", "Records", Icons.Default.Folder)
    object Profile : DoctorScreen("profile_content", "Profile", Icons.Default.Person)
}

val bottomNavItems = listOf(
    DoctorScreen.Home,
    DoctorScreen.Tests,
    DoctorScreen.Records,
    DoctorScreen.Profile,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorMainScreen(mainNavController: NavController) {
    val nestedNavController = rememberNavController()
    val navBackStackEntry by nestedNavController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentScreen = bottomNavItems.find { it.route == currentDestination?.route }

    Scaffold(
        topBar = {
            if (currentScreen != null) {
                TopAppBar(
                    title = { Text(currentScreen.label, color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2065D2))
                )
            }
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                bottomNavItems.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            nestedNavController.navigate(screen.route) {
                                popUpTo(nestedNavController.graph.findStartDestination().id) {
                                    saveState = true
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
    ) { innerPadding ->
        NavHost(
            navController = nestedNavController,
            startDestination = DoctorScreen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(DoctorScreen.Home.route) { DoctorHomeScreen(mainNavController) }
            composable(DoctorScreen.Tests.route) { TestsScreen(nestedNavController) }
            composable(DoctorScreen.Records.route) { RecordsScreen(nestedNavController) }
            composable(DoctorScreen.Profile.route) { ProfileScreen(nestedNavController) }
        }
    }
}