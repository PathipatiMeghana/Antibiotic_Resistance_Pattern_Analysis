package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.simats.antibiotic_resistance_pattern_analysis.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvancedAnalyticsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Antibiotic Resistance...", color = Color.White) },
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
            AdvancedAnalyticsCard()
            Spacer(modifier = Modifier.height(16.dp))
            FilterChips()
            Spacer(modifier = Modifier.height(16.dp))
            BarChartAnalysis()
            Spacer(modifier = Modifier.height(16.dp))
            ResultPercentages()
            Spacer(modifier = Modifier.height(16.dp))
            ActionButtons()
            Spacer(modifier = Modifier.height(16.dp))
            OtherVisualizations()
            Spacer(modifier = Modifier.height(16.dp))
            ReportButtons(navController)
        }
    }
}

@Composable
fun AdvancedAnalyticsCard() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Box(modifier = Modifier.height(150.dp)) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_background), // Replace with your actual image
                contentDescription = "Advanced Analytics",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text("Advanced Analytics", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("Interactive resistance pattern visualization", color = Color.White.copy(alpha = 0.8f))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterChips() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(selected = true, onClick = { /*TODO*/ }, label = { Text("Resistance Pattern") })
        FilterChip(selected = false, onClick = { /*TODO*/ }, label = { Text("Sensitivity %") })
        FilterChip(selected = false, onClick = { /*TODO*/ }, label = { Text("By E") })
    }
}

@Composable
fun BarChartAnalysis() {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Antibiotic Resistance Pattern", fontWeight = FontWeight.Bold)
            Text("Distribution across sensitivity categories", color = Color.Gray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFF2065D2))) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    Text("Bar Chart Analysis", color = Color.White, modifier = Modifier.padding(start = 8.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            BarChart()
            Spacer(modifier = Modifier.height(16.dp))
            ChartLegend()
        }
    }
}

@Composable
fun BarChart() {
    // This is a simplified placeholder for a bar chart.
    // For a real app, you would use a charting library like MPAndroidChart or a custom Canvas implementation.
    val data = listOf(1.0f, 0.8f, 1.0f, 0.9f, 1.0f, 0.8f, 1.0f, 0.8f, 1.0f)
    val colors = listOf(Color.Green, Color.Red, Color.Green, Color.Yellow, Color.Green, Color.Red, Color.Green, Color.Red, Color.Green)
    Canvas(modifier = Modifier
        .fillMaxWidth()
        .height(200.dp)) { 
        val barWidth = size.width / (data.size * 2)
        data.forEachIndexed { index, value ->
            val barHeight = value * size.height
            val startX = (index * 2 + 0.5f) * barWidth
            drawLine(
                color = colors[index],
                start = Offset(x = startX, y = size.height),
                end = Offset(x = startX, y = size.height - barHeight),
                strokeWidth = barWidth
            )
        }
    }
}

@Composable
fun ChartLegend() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        LegendItem(color = Color.Green, text = "Sensitive")
        LegendItem(color = Color.Yellow, text = "Intermediate")
        LegendItem(color = Color.Red, text = "Resistant")
    }
}

@Composable
fun LegendItem(color: Color, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(10.dp).background(color, CircleShape))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun ResultPercentages() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
        PercentageCard("73%", "Sensitive", Color(0xFFE8F5E9), Color(0xFF4CAF50))
        PercentageCard("9%", "Intermediate", Color(0xFFFFF3E0), Color(0xFFFB8C00))
        PercentageCard("18%", "Resistant", Color(0xFFFFEBEE), Color(0xFFF44336))
    }
}

@Composable
fun PercentageCard(percentage: String, label: String, backgroundColor: Color, textColor: Color) {
    Card(shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = backgroundColor), modifier = Modifier.padding(4.dp)) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(percentage, fontWeight = FontWeight.Bold, fontSize = 24.sp, color = textColor)
            Text(label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ActionButtons() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick = { /*TODO*/ }, modifier = Modifier.weight(1f)) {
            Icon(Icons.Default.Download, contentDescription = "Export Data")
            Spacer(modifier = Modifier.width(4.dp))
            Text("Export Data")
        }
        OutlinedButton(onClick = { /*TODO*/ }, modifier = Modifier.weight(1f)) {
            Icon(Icons.Default.Share, contentDescription = "Share Report")
            Spacer(modifier = Modifier.width(4.dp))
            Text("Share Report")
        }
    }
}

@Composable
fun OtherVisualizations() {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Other Visualizations", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                VisualizationOption(icon = Icons.Default.PieChart, label = "Pie Chart")
                VisualizationOption(icon = Icons.Default.ShowChart, label = "Heat Map")
                VisualizationOption(icon = Icons.Default.TrendingUp, label = "Trends")
            }
        }
    }
}

@Composable
fun VisualizationOption(icon: ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(modifier = Modifier.size(50.dp).clip(RoundedCornerShape(8.dp)).background(Color.LightGray.copy(alpha = 0.5f)), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = label, tint = Color(0xFF2065D2))
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun ReportButtons(navController: NavController) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick = { navController.navigate("generate_report") }, modifier = Modifier.weight(1f)) {
            Text("Generate Report")
        }
        Button(onClick = { navController.navigate("doctor_home") }, modifier = Modifier.weight(1f)) {
            Text("Back to Home")
        }
    }
}
