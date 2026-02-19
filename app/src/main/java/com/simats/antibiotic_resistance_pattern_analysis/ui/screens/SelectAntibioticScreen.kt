package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.Science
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SelectAntibioticScreen(navController: NavController) {
    var selectedAntibiotics by remember { mutableStateOf(setOf<String>()) }

    val antibiotics = listOf(
        "Amoxicillin", "Ciprofloxacin", "Azithromycin", "Ceftriaxone",
        "Doxycycline", "Vancomycin", "Metronidazole", "Gentamicin",
        "Levofloxacin", "Clindamycin", "Trimethoprim-Sulfamethoxazole", "Cefuroxime",
        "Meropenem", "Linezolid", "Piperacillin-Tazobactam"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Antibiotics", color = Color.White) },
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
                    text = "Select one or more antibiotics tested (${selectedAntibiotics.size} selected)",
                    modifier = Modifier.padding(16.dp),
                    color = Color.Black
                )
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                maxItemsInEachRow = 2
            ) {
                antibiotics.forEach { antibiotic ->
                    val isSelected = selectedAntibiotics.contains(antibiotic)
                    AntibioticCard(
                        text = antibiotic,
                        isSelected = isSelected,
                        onClick = {
                            selectedAntibiotics = if (isSelected) {
                                selectedAntibiotics - antibiotic
                            } else {
                                selectedAntibiotics + antibiotic
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(onClick = { /*TODO*/ }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Add, contentDescription = "Add New")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add New")
                }
                OutlinedButton(onClick = { /*TODO*/ }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Science, contentDescription = "Combinations")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Combinations")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(onClick = { /*TODO*/ }, modifier = Modifier.fillMaxWidth()) {
                Text("Add Custom")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("test_method") },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedAntibiotics.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2065D2))
            ) {
                Text(text = "Next (${selectedAntibiotics.size})")
            }
        }
    }
}

@Composable
private fun AntibioticCard(text: String, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .padding(bottom = 16.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFE3F2FD) else Color.White
        ),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) Color(0xFF2065D2) else Color.LightGray)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.LocalPharmacy,
                contentDescription = text,
                modifier = Modifier.height(40.dp),
                tint = if (isSelected) Color(0xFF2065D2) else Color.Gray
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = text,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                color = if (isSelected) Color(0xFF2065D2) else Color.Black
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SelectAntibioticScreenPreview() {
    SelectAntibioticScreen(rememberNavController())
}
