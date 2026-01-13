package com.example.civiq.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// --- Constants for Colors ---
object AppColors {
    val Blue900 = Color(0xFF1E3A8A)
    val Blue600 = Color(0xFF3B82F6)
    val Blue800 = Color(0xFF2563EB)

    val Blue500 = Color(0xFF4FC3F7)
    val Blue700 = Color(0xFF1D4ED8) // Added
    val Blue200 = Color(0xFFBFDBFE) // Added
    val Blue100 = Color(0xFFDBEAFE) // Added
    val Blue50  = Color(0xFFEFF6FF)
    val Red600 = Color(0xFFEF4444)
    val Red500 = Color(0xFFF87171)


    val Slate900 = Color(0xFF0F172A)
    val Slate600 = Color(0xFF475569)
    val Slate500 = Color(0xFF64748B)
    val Slate400 = Color(0xFF94A3B8) //
    val Slate300 = Color(0xFFCBD5E1)
    val Slate700 = Color(0xFF475569)

    val Slate200 = Color(0xFFE2E8F0)
    val Slate100 = Color(0xFFF1F5F9)
    val Slate50  = Color(0xFFF8FAFC)

    val Green600 = Color(0xFF16A34A)
    val Green500 = Color(0xFF22C55E) // Added

    val Yellow300 = Color(0xFFFDE047) // Added
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppHeader(
    navController: NavController,
    title: String = "CIVIQ",
    showBack: Boolean = false
) {
    TopAppBar( // CHANGED from SmallTopAppBar
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Logo Section
                if (title == "CIVIQ") {
                    Surface(
                        color = AppColors.Blue900,
                        shape = RoundedCornerShape(4.dp),
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.AccountBalance, null, tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text("CIVIQ", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AppColors.Blue900)
                        Text("OFFICIAL PORTAL", fontSize = 10.sp, letterSpacing = 1.sp, color = AppColors.Slate500)
                    }
                } else {
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AppColors.Slate900)
                }
            }
        },
        navigationIcon = {
            if (showBack) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ChevronLeft, "Back", tint = AppColors.Slate600)
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White), // CHANGED
        actions = {
            // Profile Badge
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(end = 16.dp)) {
                Column(horizontalAlignment = Alignment.End, modifier = Modifier.padding(end = 8.dp)) {
                    Text("John Smith", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AppColors.Slate900)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(6.dp).background(AppColors.Green600, CircleShape))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("VERIFIED", fontSize = 9.sp, color = AppColors.Green600, fontWeight = FontWeight.Medium)
                    }
                }
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = AppColors.Slate200,
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("JS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AppColors.Slate600)
                    }
                }
            }
        }
    )
}

@Composable
fun ChatMessageItem(
    message: String,
    timestamp: String,
    isUser: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        if (!isUser) {
            Surface(
                color = AppColors.Blue900,
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.SmartToy, null, tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Column(horizontalAlignment = if (isUser) Alignment.End else Alignment.Start) {
            Surface(
                color = if (isUser) Color.White else AppColors.Blue50,
                shape = if (isUser) RoundedCornerShape(8.dp, 0.dp, 8.dp, 8.dp) else RoundedCornerShape(0.dp, 8.dp, 8.dp, 8.dp),
                border = if (isUser) BorderStroke(1.dp, AppColors.Slate200) else BorderStroke(1.dp, Color(0xFFDBEAFE)),
                shadowElevation = 1.dp,
                modifier = Modifier.widthIn(max = 280.dp)
            ) {
                Text(
                    text = message,
                    modifier = Modifier.padding(12.dp),
                    fontSize = 14.sp,
                    color = AppColors.Slate900,
                    lineHeight = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(timestamp, fontSize = 10.sp, color = AppColors.Slate500)
        }

        if (isUser) {
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
                color = AppColors.Slate200,
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Person, null, tint = AppColors.Slate600, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
fun OfficialBanner(
    message: String,
    icon: ImageVector = Icons.Outlined.Notifications
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
            .background(AppColors.Blue50)
            .padding(16.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(icon, null, tint = AppColors.Blue900, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                "ANNOUNCEMENT",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = AppColors.Blue900
            )
            Text(
                message,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = AppColors.Blue900
            )
        }
    }
}

@Composable
fun ServiceCardItem(
    title: String,
    description: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) { // Fixed intrinsicHeight error
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(4.dp)
                    .background(Color.Transparent)
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Surface(
                        color = AppColors.Slate100,
                        shape = RoundedCornerShape(4.dp),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(icon, null, tint = AppColors.Blue900)
                        }
                    }
                    Icon(Icons.Default.ArrowForward, null, tint = AppColors.Slate200)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AppColors.Slate900)
                Spacer(modifier = Modifier.height(4.dp))
                Text(description, fontSize = 13.sp, color = AppColors.Slate600, lineHeight = 18.sp)
            }
        }
    }
}