package com.example.civiq.ui.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.navigation.Screen

@Composable
fun RejectionRiskScreen(navController: NavController) {
    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Risk Analysis",
                showBack = true
            )
        },
        bottomBar = {
            Surface(shadowElevation = 8.dp) {
                Button(
                    onClick = { navController.navigate(Screen.DocumentChecklist.route) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.Blue900
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("I Understand, Continue")
                }
            }
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            /* ---------- Warning Banner ---------- */
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFFBEB), RoundedCornerShape(8.dp))
                    .border(1.dp, Color(0xFFFDE68A), RoundedCornerShape(8.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Warning, null, tint = Color(0xFFD97706))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        "Common Rejection Reasons",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF92400E)
                    )
                    Text(
                        "Avoid these common mistakes to ensure approval.",
                        fontSize = 12.sp,
                        color = Color(0xFF92400E)
                    )
                }
            }

            RiskCard(
                title = "Photo Quality",
                desc = "Photos with glasses or shadows are the #1 cause of rejection.",
                isCritical = true
            )

            RiskCard(
                title = "Incorrect Fee Amount",
                desc = "Sending cash or the wrong check amount results in immediate return.",
                isCritical = true
            )

            RiskCard(
                title = "Signature Mismatch",
                desc = "Ensure your signature matches your ID exactly.",
                isCritical = false
            )
        }
    }
}

@Composable
private fun RiskCard(
    title: String,
    desc: String,
    isCritical: Boolean
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row {

            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(
                        if (isCritical) AppColors.Red500 else AppColors.Blue500
                    )
            )

            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    if (isCritical) Icons.Default.Cancel else Icons.Default.Info,
                    contentDescription = null,
                    tint = if (isCritical) AppColors.Red500 else AppColors.Blue500
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        title,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.Slate900
                    )
                    Text(
                        desc,
                        fontSize = 13.sp,
                        color = AppColors.Slate600
                    )
                }
            }
        }
    }
}
