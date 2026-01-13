package com.example.civiq.ui.history

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.data.model.AppStatus
import com.example.civiq.data.model.ApplicationHistoryItem
import com.example.civiq.data.model.HistoryRepository
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.components.BottomNavBar

@Composable
fun HistoryScreen(
    navController: NavController
) {
    val history = remember { HistoryRepository.getHistory() }

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Application History",
                showBack = true
            )
        },
        bottomBar = {
            BottomNavBar(navController)
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(history) { item ->
                HistoryCard(item) {
                    navController.navigate("application_detail/${item.id}")
                }
            }
        }
    }
}

@Composable
fun HistoryCard(
    item: ApplicationHistoryItem,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // Top Row
            Row(verticalAlignment = Alignment.Top) {
                Surface(
                    color = item.bgColor,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(item.icon, null, tint = item.color)
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(item.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("ID: ${item.id}", fontSize = 12.sp, color = AppColors.Slate500)
                }

                Text(item.date, fontSize = 12.sp, color = AppColors.Slate500)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Divider(color = AppColors.Slate100)
            Spacer(modifier = Modifier.height(12.dp))

            // Bottom Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusBadge(item.status)

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "View Details",
                        fontSize = 12.sp,
                        color = AppColors.Blue900,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        Icons.Default.ChevronRight,
                        null,
                        tint = AppColors.Blue900,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun StatusBadge(status: AppStatus) {
    val (text, bg, content) = when (status) {
        AppStatus.COMPLETED ->
            Triple("Completed", Color(0xFFDCFCE7), Color(0xFF166534))
        AppStatus.IN_PROGRESS ->
            Triple("In Progress", Color(0xFFDBEAFE), Color(0xFF1E40AF))
        AppStatus.ACTION_REQUIRED ->
            Triple("Action Required", Color(0xFFFEF3C7), Color(0xFF92400E))
    }

    Surface(
        color = bg,
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = text,
            color = content,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
