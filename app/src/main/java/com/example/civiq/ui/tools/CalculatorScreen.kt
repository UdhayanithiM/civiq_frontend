package com.example.civiq.ui.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader

@Composable
fun CalculatorScreen(navController: NavController) {
    var count by remember { mutableStateOf(1) }

    val basePrice = 130
    val executionFee = 35

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Fee Estimator",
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

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {

                    /* ---------- Header ---------- */
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            color = AppColors.Blue100,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    Icons.Default.Calculate,
                                    null,
                                    tint = AppColors.Blue800
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            "Passport Fees",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = AppColors.Slate900
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    /* ---------- Counter ---------- */
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Number of Applicants",
                            fontWeight = FontWeight.Medium,
                            color = AppColors.Slate700
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FilledIconButton(
                                onClick = { if (count > 1) count-- },
                                colors = IconButtonDefaults.filledIconButtonColors(
                                    containerColor = AppColors.Slate200,
                                    contentColor = Color.Black
                                ),
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(Icons.Default.Remove, null, modifier = Modifier.size(16.dp))
                            }

                            Text(
                                "$count",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            FilledIconButton(
                                onClick = { count++ },
                                colors = IconButtonDefaults.filledIconButtonColors(
                                    containerColor = AppColors.Slate200,
                                    contentColor = Color.Black
                                ),
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(Icons.Default.Add, null, modifier = Modifier.size(16.dp))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Divider(color = AppColors.Slate300)
                    Spacer(modifier = Modifier.height(16.dp))

                    /* ---------- Breakdown ---------- */
                    FeeRow(
                        "Application Fee ($$basePrice × $count)",
                        "$${basePrice * count}"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    FeeRow(
                        "Execution Fee ($$executionFee × $count)",
                        "$${executionFee * count}"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    /* ---------- Total ---------- */
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Total Estimate",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = AppColors.Blue800
                        )

                        Text(
                            "$${(basePrice + executionFee) * count}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = AppColors.Blue800
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FeeRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            label,
            fontSize = 14.sp,
            color = AppColors.Slate500
        )

        Text(
            value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = AppColors.Slate900
        )
    }
}
