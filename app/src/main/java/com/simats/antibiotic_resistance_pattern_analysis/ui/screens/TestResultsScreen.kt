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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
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
fun TestResultsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Test Results", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2065D2))
            )
        },
        containerColor = Color(0xFFF0F4FC)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            AnalysisSummaryCard()
            Spacer(modifier = Modifier.height(16.dp))
            Text("Antibiotic Results", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            AntibioticResult("Amoxicillin", "Resistant", Icons.Default.Close, Color.Red)
            AntibioticResult("Ciprofloxacin", "Sensitive", Icons.Default.CheckCircle, Color.Green)
            AntibioticResult("Ceftriaxone", "Intermediate", Icons.Default.Error, Color.Yellow)
            AntibioticResult("Gentamicin", "Sensitive", Icons.Default.CheckCircle, Color.Green)
            Spacer(modifier = Modifier.height(16.dp))
            Row {
                OutlinedButton(onClick = { /*TODO*/ }, modifier = Modifier.weight(1f)) {
                    Text("Recommendations")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = { navController.navigate("advanced_analytics") }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.TrendingUp, contentDescription = "Visualize")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Visualize")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = { navController.navigate("doctor_home") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Complete & Return to Home")
            }
        }
    }
}

@Composable
fun AnalysisSummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2065D2)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Analysis Complete", color = Color.White, fontWeight = FontWeight.Bold)
                Text("50%", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("Resistance Rate", color = Color.White.copy(alpha = 0.8f))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("", color = Color.White, fontWeight = FontWeight.Bold)
                Text("4/8", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("Effective Options", color = Color.White.copy(alpha = 0.8f))
            }
        }
    }
}

@Composable
fun AntibioticResult(name: String, result: String, icon: ImageVector, iconColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = result,
                    tint = iconColor,
                    modifier = Modifier
                        .size(24.dp)
                        .background(iconColor.copy(alpha = 0.1f), CircleShape)
                        .padding(4.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(name, fontWeight = FontWeight.Bold)
                    Text(result, color = Color.Gray, fontSize = 12.sp)
                }
            }
        }
    }
}
