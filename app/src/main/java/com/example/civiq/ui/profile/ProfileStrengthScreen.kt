package com.example.civiq.ui.profile

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke // FIXED: Added missing import
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.data.model.AdvancedRepository
import com.example.civiq.data.model.ProfileTask
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader

@Composable
fun ProfileStrengthScreen(navController: NavController) {

    val tasks = AdvancedRepository.getProfileTasks()
    val achievements = AdvancedRepository.getAchievements()

    val completedCount = tasks.count { it.isCompleted }
    val progress = if (tasks.isNotEmpty()) completedCount.toFloat() / tasks.size else 0f
    val animatedProgress by animateFloatAsState(targetValue = progress, label = "progress")

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Profile Strength",
                showBack = true
            )
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            /* ---------- HERO PROGRESS ---------- */
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        AppColors.Blue900,
                                        AppColors.Blue700, // Now valid
                                        AppColors.Slate900
                                    )
                                )
                            )
                            .padding(24.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    "Your Progress",
                                    color = AppColors.Blue200, // Now valid
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    "${(progress * 100).toInt()}% Complete",
                                    color = Color.White,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "$completedCount of ${tasks.size} sections completed",
                                    color = AppColors.Blue100, // Now valid
                                    fontSize = 14.sp
                                )
                            }

                            Box(contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(
                                    progress = { 1f },
                                    color = Color.White.copy(alpha = 0.2f),
                                    modifier = Modifier.size(80.dp),
                                    strokeWidth = 8.dp,
                                )
                                CircularProgressIndicator(
                                    progress = { animatedProgress },
                                    color = Color.White,
                                    modifier = Modifier.size(80.dp),
                                    strokeWidth = 8.dp,
                                )
                                Icon(Icons.Default.TrendingUp, null, tint = Color.White)
                            }
                        }
                    }
                }
            }

            /* ---------- ACHIEVEMENTS ---------- */
            item {
                Text("Achievements", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    achievements.forEach {
                        AchievementCard(it, Modifier.weight(1f))
                    }
                }
            }

            /* ---------- TASKS ---------- */
            item {
                Text("Profile Sections", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    tasks.forEach { ProfileTaskCard(it) }
                }
            }
        }
    }
}

@Composable
private fun AchievementCard(
    ach: com.example.civiq.data.model.Achievement,
    modifier: Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = if (ach.isUnlocked) BorderStroke(2.dp, AppColors.Yellow300) else null // Now valid
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .alpha(if (ach.isUnlocked) 1f else 0.5f)
        ) {
            Surface(
                color = if (ach.isUnlocked) Color(ach.colorStart) else AppColors.Slate200,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        ach.icon,
                        null,
                        tint = if (ach.isUnlocked) Color.White else Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(ach.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

@Composable
private fun ProfileTaskCard(task: ProfileTask) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) { // Fixed height issue

            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(if (task.isCompleted) AppColors.Green500 else AppColors.Slate200) // Now valid
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        task.icon,
                        null,
                        tint = if (task.isCompleted) AppColors.Green500 else AppColors.Slate400 // Now valid
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(task.label, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))

                    Icon(
                        if (task.isCompleted)
                            Icons.Default.CheckCircle
                        else
                            Icons.Default.RadioButtonUnchecked,
                        null,
                        tint = if (task.isCompleted) AppColors.Green500 else Color.Gray // Now valid
                    )
                }

                Spacer(Modifier.height(4.dp))
                Text(task.desc, fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}