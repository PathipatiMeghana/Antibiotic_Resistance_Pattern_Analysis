package com.simats.antibiotic_resistance_pattern_analysis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.simats.antibiotic_resistance_pattern_analysis.ui.screens.*
import com.simats.antibiotic_resistance_pattern_analysis.ui.theme.Antibiotic_Resistance_Pattern_AnalysisTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Antibiotic_Resistance_Pattern_AnalysisTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController = navController)
        }
        composable("login") {
            LoginScreen(navController = navController)
        }
        composable("signup") {
            SignUpScreen(navController = navController)
        }
        composable("forgot_password") {
            ForgotPasswordScreen(navController = navController)
        }
        composable("role") {
            RoleSelectionScreen(navController = navController)
        }
        composable("doctor_home") {
            DoctorHomeScreen(navController = navController)
        }
        composable("lab_technician_home") {
            LabTechnicianHomeScreen(navController = navController)
        }
        composable("personal_info") {
            PersonalInfoScreen(navController = navController)
        }
        composable("hospital_info") {
            HospitalInfoScreen(navController = navController)
        }
        composable("sample_info") {
            SampleInfoScreen(navController = navController)
        }
        composable("collection_info") {
            CollectionInfoScreen(navController = navController)
        }
        composable("additional_details") {
            AdditionalDetailsScreen(navController = navController)
        }
        composable("new_patient") {
            NewPatientScreen(navController = navController)
        }
        composable("bacteria_database") {
            BacteriaDatabaseScreen(navController = navController)
        }
        composable("gram_type") {
            GramTypeScreen(navController = navController)
        }
        composable("antibiotic_testing") {
            TestsScreen(navController = navController)
        }
        composable("select_antibiotics") {
            SelectAntibioticsScreen(navController = navController)
        }
        composable("test_method") {
            TestMethodScreen(navController = navController)
        }
        composable("zone_of_inhibition") {
            ZoneOfInhibitionScreen(navController = navController)
        }
        composable("sensitivity_result") {
            SensitivityResultScreen(navController = navController)
        }
        composable("ast_plate_image") {
            AstPlateImageScreen(navController = navController)
        }
        composable("lab_report_upload") {
            LabReportUploadScreen(navController = navController)
        }
        composable("home") {
            DoctorHomeScreen(navController = navController)
        }
        composable("tests") {
            TestsScreen(navController = navController)
        }
        composable("records") {
            RecordsScreen(navController = navController)
        }
        composable("profile") {
            ProfileScreen(navController = navController)
        }
    }
}

@Composable
fun SplashScreen(navController: NavController, modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color(0xFF2065D2)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(vertical = 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                modifier = Modifier.size(120.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Timeline,
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(88.dp),
                    tint = Color(0xFF2065D2)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "AntiResist",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "Analyzer",
                fontSize = 28.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Antibiotic Resistance Pattern Analysis",
                fontSize = 16.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = "Version 1.0.0",
                fontSize = 14.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(48.dp))
            Button(
                onClick = { navController.navigate("login") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 48.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues(),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(Color(0xFF6A11CB), Color(0xFF2575FC))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Get Started", color = Color.White, fontSize = 18.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    Antibiotic_Resistance_Pattern_AnalysisTheme {
        val navController = rememberNavController()
        SplashScreen(navController)
    }
}
