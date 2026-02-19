package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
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

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SelectAntibioticsScreen(navController: NavController) {
    var selectedAntibiotics by remember { mutableStateOf(setOf<String>()) }
    val antibiotics = remember {
        mutableStateOf(
            listOf(
                "Amoxicillin", "Ciprofloxacin", "Azithromycin", "Ceftriaxone", "Doxycycline",
                "Vancomycin", "Metronidazole", "Gentamicin", "Levofloxacin", "Clindamycin",
                "Trimethoprim-Sulfamethoxazole", "Cefuroxime", "Meropenem", "Linezolid",
                "Piperacillin-Tazobactam"
            )
        )
    }
    var showAddNewDialog by remember { mutableStateOf(false) }
    var showCombinationsDialog by remember { mutableStateOf(false) }
    var newAntibioticName by remember { mutableStateOf("") }

    fun onAntibioticSelected(antibiotic: String) {
        selectedAntibiotics = if (selectedAntibiotics.contains(antibiotic)) {
            selectedAntibiotics - antibiotic
        } else {
            selectedAntibiotics + antibiotic
        }
    }

    if (showAddNewDialog) {
        AlertDialog(
            onDismissRequest = { showAddNewDialog = false },
            title = { Text("Add New Antibiotic") },
            text = {
                TextField(
                    value = newAntibioticName,
                    onValueChange = { newAntibioticName = it },
                    label = { Text("Antibiotic Name") }
                )
            },
            confirmButton = {
                Button(onClick = {
                    if (newAntibioticName.isNotBlank()) {
                        antibiotics.value = antibiotics.value + newAntibioticName
                        selectedAntibiotics = selectedAntibiotics + newAntibioticName
                        newAntibioticName = ""
                        showAddNewDialog = false
                    }
                }) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddNewDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showCombinationsDialog) {
        AlertDialog(
            onDismissRequest = { showCombinationsDialog = false },
            title = { Text("Antibiotic Combinations") },
            text = { Text("Select multiple antibiotics from the list to create a combination.") },
            confirmButton = {
                Button(onClick = { showCombinationsDialog = false }) {
                    Text("OK")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Antibiotics", color = Color.White) },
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
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Text(
                    text = "Select one or more antibiotics tested (${selectedAntibiotics.size} selected)",
                    modifier = Modifier.padding(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                maxItemsInEachRow = 2
            ) {
                antibiotics.value.forEach { antibiotic ->
                    AntibioticCard(
                        text = antibiotic,
                        isSelected = selectedAntibiotics.contains(antibiotic),
                        onClick = { onAntibioticSelected(antibiotic) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OutlinedButton(onClick = { showAddNewDialog = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add New")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add New")
                }
                OutlinedButton(onClick = { showCombinationsDialog = true }) {
                    Icon(Icons.Default.Science, contentDescription = "Combinations")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Combinations")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = { /* TODO: Add custom antibiotic */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Custom")
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { navController.navigate("test_method") },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedAntibiotics.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2065D2))
            ) {
                Text("Next (${selectedAntibiotics.size})")
            }
        }
    }
}

@Composable
private fun AntibioticCard(text: String, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier) {
    Card(
        modifier = modifier
            .padding(bottom = 8.dp)
            .clickable(onClick = onClick)
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) Color(0xFF2065D2) else Color.LightGray,
                shape = RoundedCornerShape(8.dp)
            ),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFE3F2FD) else Color.White
        )
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                Icons.Default.Science,
                contentDescription = null,
                tint = if (isSelected) Color(0xFF2065D2) else Color.Gray
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}
