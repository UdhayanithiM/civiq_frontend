package com.example.civiq.ui.flow

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.data.model.AdvancedFlowRepository
import com.example.civiq.data.model.EstimateItem
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.components.AppColors

@Composable
fun TimelineScreen(navController: NavController) {
    val timeEstimates = AdvancedFlowRepository.getTimeEstimates()
    val costEstimates = AdvancedFlowRepository.getCostEstimates()

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Estimates",
                showBack = true
            )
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
            // Time Card
            EstimateCard(
                title = "Time Estimate",
                icon = Icons.Default.Schedule,
                iconColor = AppColors.Blue900,
                bgColor = Color(0xFFDBEAFE),
                items = timeEstimates
            )

            // Cost Card
            EstimateCard(
                title = "Cost Breakdown",
                icon = Icons.Default.AttachMoney,
                iconColor = Color(0xFF14532D),
                bgColor = Color(0xFFDCFCE7),
                items = costEstimates
            ) {
                Divider(color = Color(0xFFE2E8F0))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "Total",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = AppColors.Slate900
                    )
                    Text(
                        "$165.00",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = AppColors.Blue900
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { /* Compare Options */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.Blue900),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Compare Options", fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun EstimateCard(
    title: String,
    icon: ImageVector,
    iconColor: Color,
    bgColor: Color,
    items: List<EstimateItem>,
    footer: (@Composable () -> Unit)? = null
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(color = bgColor, shape = RoundedCornerShape(8.dp)) {
                    Icon(
                        icon,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = AppColors.Slate900
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            items.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(item.label, color = Color.Gray, fontSize = 14.sp)
                    Text(
                        item.value,
                        fontWeight = FontWeight.Bold,
                        color = if (item.isHighlight) AppColors.Blue900 else AppColors.Slate900
                    )
                }
                if (index < items.lastIndex) {
                    Divider(color = Color(0xFFF1F5F9))
                }
            }

            if (footer != null) {
                Spacer(modifier = Modifier.height(8.dp))
                footer()
            }
        }
    }
}
