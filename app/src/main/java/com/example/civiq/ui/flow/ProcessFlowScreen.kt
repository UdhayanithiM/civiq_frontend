package com.example.civiq.ui.flow

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.data.model.AdvancedFlowRepository
import com.example.civiq.data.model.ProcessStep
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.navigation.Screen

@Composable
fun ProcessFlowScreen(navController: NavController) {
    val steps = AdvancedFlowRepository.getProcessSteps()

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Process Overview",
                showBack = true
            )
        },
        containerColor = Color(0xFFF8FAFC)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(1.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {

                    Text(
                        "Step-by-Step Guide",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF0F172A)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Box {
                        // Vertical line
                        Box(
                            modifier = Modifier
                                .padding(start = 15.dp, top = 10.dp, bottom = 10.dp)
                                .width(2.dp)
                                .fillMaxHeight(0.85f)
                                .background(Color(0xFFE2E8F0))
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(32.dp)) {
                            steps.forEachIndexed { index, step ->
                                ProcessStepRow(
                                    step = step,
                                    isCurrent = index == 0
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { navController.navigate(Screen.Timeline.route) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE2E8F0),
                        contentColor = Color(0xFF0F172A)
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("View Timeline")
                }

                Button(
                    onClick = { navController.navigate(Screen.Home.route) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1E3A8A)
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Save & Exit")
                }
            }
        }
    }
}

@Composable
fun ProcessStepRow(step: ProcessStep, isCurrent: Boolean) {
    Row {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(Color.White, CircleShape)
                .border(
                    2.dp,
                    if (isCurrent) Color(0xFF1E3A8A) else Color(0xFFCBD5E1),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isCurrent) {
                Box(
                    Modifier
                        .size(12.dp)
                        .background(Color(0xFF1E3A8A), CircleShape)
                )
            } else {
                Box(
                    Modifier
                        .size(12.dp)
                        .border(1.dp, Color(0xFFCBD5E1), CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                step.title,
                fontWeight = FontWeight.Bold,
                color = if (isCurrent) Color(0xFF1E3A8A) else Color(0xFF0F172A)
            )
            Text(step.desc, fontSize = 12.sp, color = Color.Gray)
        }
    }
}
