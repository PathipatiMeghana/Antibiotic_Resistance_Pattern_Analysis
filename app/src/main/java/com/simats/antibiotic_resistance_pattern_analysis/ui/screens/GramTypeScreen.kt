package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GramTypeScreen(navController: NavController) {
    var selectedGramType by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gram Type", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2065D2)
                )
            )
        },
        containerColor = Color(0xFFF0F4FC)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Text(
                    text = "Select the Gram staining result for the identified bacteria",
                    modifier = Modifier.padding(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            GramTypeCard(
                text = "Gram Positive",
                subtext = "Purple/Violet staining",
                isSelected = selectedGramType == "Positive",
                onClick = { selectedGramType = "Positive" },
                isPositive = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            GramTypeCard(
                text = "Gram Negative",
                subtext = "Pink/Red staining",
                isSelected = selectedGramType == "Negative",
                onClick = { selectedGramType = "Negative" },
                isPositive = false
            )
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { navController.navigate("select_antibiotics") },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedGramType != null,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8E99F3)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Next: Antibiotic Testing", color = Color.White, modifier = Modifier.padding(vertical = 8.dp))
            }
        }
    }
}

@Composable
private fun GramTypeCard(
    text: String,
    subtext: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    isPositive: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) Color(0xFF8E99F3) else Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFF0EFFF) else Color.White
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isPositive) Color(0xFFE3D8F3) else Color(0xFFF8DDE3)
                )
            ) {
                Icon(
                    imageVector = if (isPositive) Icons.Default.Add else Icons.Default.Remove,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(24.dp),
                    tint = if (isPositive) Color(0xFF6A11CB) else Color(0xFFD32F2F)
                )
            }
            Spacer(modifier = Modifier.size(16.dp))
            Column {
                Text(text = text, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(text = subtext, fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}
