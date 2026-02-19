package com.simats.antibiotic_resistance_pattern_analysis.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource

@Composable
fun FullScreenBackground(screenKey: String) {
    val context = LocalContext.current
    val id = context.resources.getIdentifier("bg_$screenKey", "drawable", context.packageName)
    if (id != 0) {
        Image(
            painter = painterResource(id),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    } else {
        val brush = when (screenKey) {
            "home" -> Brush.verticalGradient(listOf(Color(0xFF1976D2), Color(0xFF42A5F5)))
            "form" -> Brush.verticalGradient(listOf(Color(0xFF2065D2), Color(0xFFF5F5F5)))
            else -> Brush.linearGradient(listOf(Color(0xFFF5F5F5), Color(0xFFF5F5F5)))
        }
        Box(modifier = Modifier.fillMaxSize().background(brush))
    }
}
