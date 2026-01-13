package com.example.civiq.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.civiq.data.model.UserFeaturesRepository
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader

@Composable
fun NotificationsScreen(navController: NavController) {
    val notifications = UserFeaturesRepository.getNotifications()

    Scaffold(
        topBar = {
            // FIXED: Using Shared AppHeader instead of broken SmallTopAppBar
            AppHeader(navController = navController, title = "Notifications", showBack = true)
        },
        containerColor = AppColors.Slate100
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(notifications) { item ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                        Surface(
                            color = item.bgColor,
                            shape = RoundedCornerShape(20.dp), // Circle
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(item.icon, null, tint = item.color, modifier = Modifier.size(20.dp))
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(item.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AppColors.Slate900)
                                Text(item.time, fontSize = 12.sp, color = AppColors.Slate500)
                            }
                            Text(item.msg, fontSize = 13.sp, color = AppColors.Slate600)
                        }
                    }
                }
            }
        }
    }
}