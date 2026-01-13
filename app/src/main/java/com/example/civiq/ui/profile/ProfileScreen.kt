package com.example.civiq.ui.profile

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.civiq.data.model.MenuItem
import com.example.civiq.data.model.ProfileStat
import com.example.civiq.data.model.Recommendation
import com.example.civiq.data.model.VerificationItem
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.components.BottomNavBar
import com.example.civiq.ui.navigation.Screen
import com.example.civiq.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    navController: NavController,
    onLogout: () -> Unit,
    viewModel: ProfileViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            // Using Shared Component
            AppHeader(navController = navController, title = "Profile", showBack = false)
        },
        bottomBar = { BottomNavBar(navController) },
        containerColor = AppColors.Slate100
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- Header Section ---
            item {
                ProfileHeader(
                    name = state.user.name,
                    initials = state.user.initials,
                    phone = state.user.phone,
                    isVerified = state.user.isVerified,
                    showSensitive = state.showSensitiveInfo,
                    onToggleSensitive = viewModel::toggleSensitiveInfo
                )
            }

            // --- Completion Card ---
            item {
                CompletionCard(
                    percent = state.user.completionPercent,
                    onClick = { navController.navigate(Screen.ProfileStrength.route) }
                )
            }

            // --- Stats Grid ---
            item {
                StatsGrid(state.stats)
            }

            // --- Verification ---
            item {
                VerificationCard(state.verifications)
            }

            // --- Recommendations ---
            if (state.recommendations.isNotEmpty()) {
                item {
                    RecommendationsCard(state.recommendations)
                }
            }

            // --- Menu ---
            item {
                Text(
                    "Account Settings",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = AppColors.Slate900,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                MenuCard(state.menuItems, navController)
            }

            // --- Logout ---
            item {
                Button(
                    onClick = onLogout,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFEF2F2), // Red 50
                        contentColor = Color(0xFFDC2626)    // Red 600
                    ),
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    elevation = ButtonDefaults.buttonElevation(0.dp)
                ) {
                    Icon(Icons.Default.ExitToApp, null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Sign Out", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

// --- SUB-COMPONENTS ---

@Composable
fun ProfileHeader(
    name: String, initials: String, phone: String,
    isVerified: Boolean, showSensitive: Boolean, onToggleSensitive: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box {
            Surface(
                color = AppColors.Blue900,
                shape = CircleShape,
                modifier = Modifier.size(80.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(initials, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }
            if (isVerified) {
                Icon(
                    Icons.Default.CheckCircle, null,
                    tint = AppColors.Green600,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .background(Color.White, CircleShape)
                        .padding(2.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(name, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = AppColors.Slate900)
                if (isVerified) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(color = AppColors.Blue50, shape = RoundedCornerShape(4.dp)) {
                        Text(
                            "Verified",
                            fontSize = 10.sp,
                            color = AppColors.Blue900,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(top = 4.dp)
                    .clickable { onToggleSensitive() }
            ) {
                Icon(
                    if (showSensitive) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                    null, modifier = Modifier.size(16.dp), tint = AppColors.Slate500
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    if (showSensitive) phone else "+1 (•••) •••-4567",
                    color = AppColors.Slate500, fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun CompletionCard(percent: Int, onClick: () -> Unit) {
    val progress by animateFloatAsState(targetValue = percent / 100f, label = "progress")

    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp),
        modifier = Modifier.clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Profile Strength", fontWeight = FontWeight.Bold, color = AppColors.Slate900)
                Text("$percent%", fontWeight = FontWeight.Bold, color = AppColors.Blue900)
            }
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                color = AppColors.Blue900,
                trackColor = AppColors.Slate200
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Complete your profile for better service access", fontSize = 12.sp, color = AppColors.Slate500)
        }
    }
}

@Composable
fun StatsGrid(stats: List<ProfileStat>) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        stats.forEach { stat ->
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(1.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val iconColor = Color(stat.colorHex)
                    Surface(
                        color = iconColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(stat.icon, null, tint = iconColor, modifier = Modifier.padding(8.dp).size(24.dp))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(stat.value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = AppColors.Slate900)
                    Text(stat.label, fontSize = 11.sp, color = AppColors.Slate500)
                }
            }
        }
    }
}

@Composable
fun VerificationCard(items: List<VerificationItem>) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(1.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Account Verification", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AppColors.Slate900)
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    items.take(2).forEach { VerificationRow(it) }
                }
                Column(modifier = Modifier.weight(1f)) {
                    items.drop(2).forEach { VerificationRow(it) }
                }
            }
        }
    }
}

@Composable
fun VerificationRow(item: VerificationItem) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 6.dp)
    ) {
        Icon(
            if (item.isVerified) Icons.Default.CheckCircle else Icons.Default.Circle,
            null,
            tint = if (item.isVerified) AppColors.Green600 else AppColors.Slate200,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(item.label, fontSize = 12.sp, color = if(item.isVerified) AppColors.Slate900 else AppColors.Slate500)
    }
}

@Composable
fun RecommendationsCard(items: List<Recommendation>) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFAF5FF)), elevation = CardDefaults.cardElevation(0.dp)) { // Purple 50
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, null, tint = Color(0xFF9333EA), modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Recommended for You", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF581C87))
            }
            Spacer(modifier = Modifier.height(12.dp))
            items.forEach { rec ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(rec.title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = AppColors.Slate900)
                        Text(rec.desc, fontSize = 11.sp, color = AppColors.Slate500)
                    }
                    if (rec.isUrgent) {
                        Icon(Icons.Default.Bolt, null, tint = Color(0xFFF59E0B), modifier = Modifier.size(16.dp))
                    }
                }
                if (items.last() != rec) Divider(color = Color(0xFFF3E8FF))
            }
        }
    }
}

@Composable
fun MenuCard(items: List<MenuItem>, navController: NavController) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(1.dp)) {
        Column {
            items.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // Navigation Logic for Menu Items
                            when (item.label) {
                                "Settings" -> navController.navigate(Screen.Settings.route)
                                "Notifications" -> navController.navigate(Screen.Notifications.route)
                                "Saved Services" -> navController.navigate(Screen.SavedServices.route)
                                "Language" -> navController.navigate(Screen.LanguageSelect.route)
                                "Help & Support" -> navController.navigate(Screen.Help.route)
                                else -> { /* No-op */ }
                            }
                        }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(item.icon, null, tint = AppColors.Slate500, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(item.label, modifier = Modifier.weight(1f), color = AppColors.Slate900, fontSize = 14.sp)
                    if (item.badge != null) {
                        Surface(
                            color = if (item.badge == "New") Color(0xFFA855F7) else Color(0xFFEF4444),
                            shape = CircleShape
                        ) {
                            Text(
                                item.badge, color = Color.White, fontSize = 10.sp,
                                fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Icon(Icons.Default.ChevronRight, null, tint = AppColors.Slate200)
                }
                if (index < items.size - 1) {
                    Divider(color = AppColors.Slate100)
                }
            }
        }
    }
}