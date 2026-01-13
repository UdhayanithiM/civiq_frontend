package com.example.civiq.ui.flow

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.data.model.AdvancedFlowRepository
import com.example.civiq.ui.components.BottomNavBar
import com.example.civiq.ui.navigation.Screen

@Composable
fun AIRecommendationScreen(navController: NavController) {
    val recommendations = AdvancedFlowRepository.getRecommendations()

    Scaffold(
        bottomBar = { BottomNavBar(navController) },
        containerColor = Color(0xFFF8FAFC)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 16.dp)) {
                Surface(color = Color(0xFFF3E8FF), shape = RoundedCornerShape(8.dp)) {
                    Icon(
                        Icons.Default.AutoAwesome,
                        null,
                        tint = Color(0xFF7E22CE),
                        modifier = Modifier.padding(8.dp).size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text("AI Insights", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF0F172A))
            }

            Text(
                "Based on your profile and recent activity, here are personalized recommendations.",
                color = Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Highlight Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Box(
                    modifier = Modifier.background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF1E3A8A), Color(0xFF0F172A))
                        )
                    )
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Tax Season Approaching", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.White)
                                Text("File before April 15 to avoid penalties.", fontSize = 14.sp, color = Color(0xFFBFDBFE))
                            }
                            Icon(Icons.Default.TrendingUp, null, tint = Color(0xFF93C5FD))
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { /* Nav to service match */ },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color(0xFF1E3A8A)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Start Filing Process")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Recommended Services", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0F172A))
            Spacer(modifier = Modifier.height(12.dp))

            // Recommendations List
            recommendations.forEach { item ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .clickable { /* Nav to detail */ },
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(item.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF0F172A))
                                if (item.priority == "High") {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Box(Modifier.size(8.dp).background(item.color, RoundedCornerShape(4.dp)))
                                }
                            }
                            Text(item.desc, fontSize = 12.sp, color = Color.Gray)
                        }
                        Icon(Icons.Default.ArrowForward, null, tint = Color.LightGray, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }
}