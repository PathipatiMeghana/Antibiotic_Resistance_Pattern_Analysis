package com.simats.antibiotic_resistance_pattern_analysis.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.DonutLarge
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.FileUpload
import androidx.compose.material.icons.outlined.NewLabel
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.simats.antibiotic_resistance_pattern_analysis.ui.components.GridItem

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TestsScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF7B2CBE))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Antibiotic Testing",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Complete workflow for resistance pattern analysis",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            maxItemsInEachRow = 2
        ) {
            val itemModifier = Modifier.weight(1f)
            GridItem(icon = Icons.Outlined.NewLabel, title = "New Test", subtitle = "Start new sensitivity test", modifier = itemModifier, onClick = { navController.navigate("select_antibiotic") })
            GridItem(icon = Icons.Outlined.Edit, title = "Sample Collection", subtitle = "Record sample information", modifier = itemModifier)
            GridItem(icon = Icons.Outlined.Biotech, title = "Bacteria Study", subtitle = "Identify bacteria type", modifier = itemModifier)
            GridItem(icon = Icons.Default.Science, title = "Antibiotic Testing", subtitle = "Select antibiotics for testing", modifier = itemModifier, onClick = { navController.navigate("select_antibiotic") })
            GridItem(icon = Icons.Outlined.DonutLarge, title = "Zone of Inhibition", subtitle = "Record inhibition zones", modifier = itemModifier)
            GridItem(icon = Icons.Outlined.Verified, title = "Sensitivity Classification", subtitle = "Classify test results", modifier = itemModifier)
            GridItem(icon = Icons.Outlined.FileUpload, title = "Upload Evidence", subtitle = "AST plate images & reports", modifier = itemModifier)
            GridItem(icon = Icons.Outlined.Settings, title = "Manage Antibiotics", subtitle = "Add & configure antibiotics", modifier = itemModifier)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Testing Workflow",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                WorkflowItem("Enter patient & sample details")
                WorkflowItem("Identify bacteria type")
                WorkflowItem("Select antibiotics for testing")
                WorkflowItem("Record zone of inhibition measurements")
                WorkflowItem("Upload AST plate images")
                WorkflowItem("Review and submit for analysis")
            }
        }
    }
}

@Composable
private fun WorkflowItem(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = "• $text", color = Color.Black, modifier = Modifier.padding(vertical = 4.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun TestsScreenPreview() {
    TestsScreen(rememberNavController())
}
