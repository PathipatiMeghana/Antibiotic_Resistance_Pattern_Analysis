package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun SensitivityResultScreen(navController: NavController) {
    var selectedResult by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sensitivity Result", color = Color.White) },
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
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Text(
                    text = "Classify the antibiotic sensitivity based on zone diameter or MIC value",
                    modifier = Modifier.padding(16.dp),
                    color = Color.Black
                )
            }

            SensitivityResultCard(
                result = "Sensitive (S)",
                description = "Antibiotic is effective",
                isSelected = selectedResult == "Sensitive",
                onClick = { selectedResult = "Sensitive" },
                icon = Icons.Default.Check,
                iconColor = Color(0xFF4CAF50),
                containerColor = Color(0xFFE8F5E9)
            )

            SensitivityResultCard(
                result = "Intermediate (I)",
                description = "Moderate effectiveness",
                isSelected = selectedResult == "Intermediate",
                onClick = { selectedResult = "Intermediate" },
                icon = Icons.Default.Warning,
                iconColor = Color(0xFFFB8C00),
                containerColor = Color(0xFFFFF3E0)
            )

            SensitivityResultCard(
                result = "Resistant (R)",
                description = "Antibiotic is not effective",
                isSelected = selectedResult == "Resistant",
                onClick = { selectedResult = "Resistant" },
                icon = Icons.Default.Close,
                iconColor = Color(0xFFF44336),
                containerColor = Color(0xFFFFEBEE)
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { navController.navigate("ast_plate_image") },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedResult != null,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2065D2)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Next: Evidence Upload", modifier = Modifier.padding(vertical = 8.dp))
            }
        }
    }
}

@Composable
private fun SensitivityResultCard(
    result: String,
    description: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector,
    iconColor: Color,
    containerColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clickable(onClick = onClick)
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) iconColor else Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) containerColor else Color.White
        )
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = result,
                tint = iconColor,
                modifier = Modifier
                    .size(40.dp)
                    .background(color = iconColor.copy(alpha = 0.1f), shape = CircleShape)
                    .padding(8.dp)
            )
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(text = result, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(text = description, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}
