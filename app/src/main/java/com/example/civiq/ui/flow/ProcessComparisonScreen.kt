package com.example.civiq.ui.flow

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader

@Composable
fun ProcessComparisonScreen(
    navController: NavController
) {
    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Online vs Offline",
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

            // --- Header Cards ---
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                // Online Card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .border(
                            2.dp,
                            AppColors.Blue900,
                            RoundedCornerShape(12.dp)
                        ),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Icon(
                            Icons.Default.Public,
                            contentDescription = null,
                            tint = AppColors.Blue900,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text("Online", fontWeight = FontWeight.Bold)
                        Text(
                            "Faster & easier",
                            fontSize = 12.sp,
                            color = AppColors.Slate500
                        )
                    }
                }

                // Offline Card
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Icon(
                            Icons.Default.Business,
                            contentDescription = null,
                            tint = AppColors.Slate500,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text("In-Person", fontWeight = FontWeight.Bold)
                        Text(
                            "Traditional way",
                            fontSize = 12.sp,
                            color = AppColors.Slate500
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // --- Comparison Table ---
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column {
                    ComparisonRow(
                        feature = "Processing Time",
                        online = "Faster",
                        offline = "Slower",
                        highlightLeft = true
                    )

                    Divider(color = AppColors.Slate200)

                    ComparisonRow(
                        feature = "Travel Required",
                        online = "Yes",
                        offline = "No",
                        highlightLeft = false,
                        iconLeft = true,
                        iconRight = true
                    )

                    Divider(color = AppColors.Slate200)

                    ComparisonRow(
                        feature = "Paperwork",
                        online = "Minimal",
                        offline = "Heavy",
                        highlightLeft = false
                    )

                    Divider(color = AppColors.Slate200)

                    ComparisonRow(
                        feature = "24/7 Access",
                        online = "Yes",
                        offline = "No",
                        highlightLeft = false,
                        iconLeft = true,
                        iconRight = true
                    )
                }
            }
        }
    }
}

@Composable
private fun ComparisonRow(
    feature: String,
    online: String,
    offline: String,
    highlightLeft: Boolean,
    iconLeft: Boolean = false,
    iconRight: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            feature,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )

        // Online column
        if (iconLeft) {
            Icon(
                if (online == "Yes") Icons.Default.Check else Icons.Default.Close,
                contentDescription = null,
                tint = if (online == "Yes") Color(0xFF22C55E) else Color(0xFFEF4444),
                modifier = Modifier.weight(1f)
            )
        } else {
            Text(
                online,
                fontSize = 14.sp,
                fontWeight = if (highlightLeft) FontWeight.Bold else FontWeight.Normal,
                color = if (highlightLeft) Color(0xFF16A34A) else AppColors.Slate900,
                modifier = Modifier.weight(1f)
            )
        }

        // Offline column
        if (iconRight) {
            Icon(
                if (offline == "Yes") Icons.Default.Check else Icons.Default.Close,
                contentDescription = null,
                tint = if (offline == "Yes") Color(0xFF22C55E) else Color(0xFFEF4444),
                modifier = Modifier.weight(1f)
            )
        } else {
            Text(
                offline,
                fontSize = 14.sp,
                color = AppColors.Slate500,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
