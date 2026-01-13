package com.example.civiq.ui.flow

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CheckCircle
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
import com.example.civiq.data.model.AdvancedRepository
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.navigation.Screen

@Composable
fun CrossDepartmentScreen(
    navController: NavController
) {
    val dependencies = AdvancedRepository.getDependencies()

    Scaffold(
        topBar = {
            // ✅ CORRECT: shared header
            AppHeader(
                navController = navController,
                title = "Dependencies",
                showBack = true
            )
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // --- Info Banner ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColors.Blue50, RoundedCornerShape(12.dp))
                    .border(1.dp, AppColors.Blue50, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.AccountBalance,
                    contentDescription = null,
                    tint = AppColors.Blue900
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        "Connected Services",
                        fontWeight = FontWeight.Bold,
                        color = AppColors.Blue900
                    )
                    Text(
                        "This service interacts with other government departments.",
                        fontSize = 12.sp,
                        color = AppColors.Slate500
                    )
                }
            }


            Spacer(Modifier.height(24.dp))

            // --- Dependencies List ---
            dependencies.forEach { dep ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(
                            dep.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = AppColors.Slate900
                        )

                        Spacer(Modifier.height(4.dp))

                        Text(
                            dep.desc,
                            fontSize = 14.sp,
                            color = AppColors.Slate500
                        )

                        Spacer(Modifier.height(12.dp))

                        if (dep.status == "VERIFIED") {
                            Surface(
                                color = Color(0xFFDCFCE7),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = Color(0xFF16A34A),
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        "Verified Automatically",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF15803D)
                                    )
                                }
                            }
                        } else {
                            Surface(
                                color = Color(0xFFFEF3C7),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = Color(0xFFD97706),
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        "Manual Check Required",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFB45309)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            Button(
                onClick = { navController.navigate(Screen.Home.route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Blue900
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Back to Home")
            }
        }
    }
}
