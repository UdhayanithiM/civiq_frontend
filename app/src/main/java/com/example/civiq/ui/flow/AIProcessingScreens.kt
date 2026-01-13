package com.example.civiq.ui.flow

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.navigation.Screen
import com.example.civiq.ui.navigation.ServiceType
import kotlinx.coroutines.delay

/* -------------------------------------------------------
   1. Intent Recognition (Loading Screen)
------------------------------------------------------- */

@Composable
fun IntentRecognitionScreen(
    navController: NavController,
    query: String
) {
    LaunchedEffect(Unit) {
        delay(2500)
        navController.navigate(Screen.ServiceMatch.route) {
            popUpTo(Screen.IntentRecognition.route) { inclusive = true }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "intent-rotation")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing)
        ),
        label = "rotationAnim"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Slate900),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .rotate(rotation)
                        .border(
                            4.dp,
                            Brush.sweepGradient(
                                listOf(Color.Transparent, Color(0xFF3B82F6))
                            ),
                            CircleShape
                        )
                )
                Icon(
                    Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = Color(0xFF93C5FD),
                    modifier = Modifier.size(40.dp)
                )
            }

            Spacer(Modifier.height(32.dp))

            Text("Analyzing Request", color = Color(0xFFBFDBFE), fontSize = 18.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                "\"$query\"",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(32.dp))

            LinearProgressIndicator(
                modifier = Modifier.width(200.dp),
                color = Color(0xFF3B82F6),
                trackColor = Color(0xFF1E293B)
            )

            Spacer(Modifier.height(8.dp))
            Text("Understanding intent...", color = Color.Gray, fontSize = 12.sp)
        }
    }
}

/* -------------------------------------------------------
   2. Service Match Screen
------------------------------------------------------- */

@Composable
fun ServiceMatchScreen(
    navController: NavController
) {
    Scaffold(
        topBar = {
            // FIXED: Using Shared AppHeader
            AppHeader(navController = navController, title = "Best Match Found", showBack = true)
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Confidence Banner
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColors.Blue50, RoundedCornerShape(8.dp))
                    .border(1.dp, Color(0xFFBFDBFE), RoundedCornerShape(8.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF2563EB))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Based on your request, I found this service for you.", fontSize = 14.sp, color = AppColors.Blue900)
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column {
                    // Blue Top Border
                    Box(Modifier.fillMaxWidth().height(4.dp).background(AppColors.Blue900))

                    Column(modifier = Modifier.padding(20.dp)) {
                        Surface(color = AppColors.Blue50, shape = RoundedCornerShape(4.dp)) {
                            Text("Department of State", color = Color(0xFF1D4ED8), fontSize = 10.sp, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Passport Renewal",
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = AppColors.Slate900
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Official application to renew an existing adult passport that is expired or near expiration.", fontSize = 14.sp, color = Color.Gray)

                        Spacer(Modifier.height(24.dp))

                        Button(
                            onClick = {
                                navController.navigate(
                                    Screen.EligibilityCheck.createRoute(ServiceType.PASSPORT)
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AppColors.Blue900
                            )
                        ) {
                            Text("Check Eligibility")
                        }

                        Spacer(Modifier.height(8.dp))

                        Button(
                            onClick = {
                                navController.navigate(
                                    Screen.ServiceDetail.createRoute(ServiceType.PASSPORT)
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AppColors.Slate100,
                                contentColor = AppColors.Slate900
                            )
                        ) {
                            Text("View Details")
                        }
                    }
                }
            }
        }
    }
}