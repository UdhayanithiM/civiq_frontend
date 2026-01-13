package com.example.civiq.ui.home

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.civiq.data.repository.StatType
import com.example.civiq.ui.components.BottomNavBar
import com.example.civiq.ui.navigation.ServiceType
import com.example.civiq.viewmodel.HomeViewModel
import androidx.navigation.NavController

@Composable
fun HomeScreen(
    navController: NavController, // Needed for BottomBar logic and navigation
    onServiceClick: (ServiceType) -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var showEligibility by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC)) // Slate 50
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // --- 1. HEADER & HERO ---
            item {
                Spacer(modifier = Modifier.height(16.dp))
                HeroSection(userName = state.userName)
            }

            // --- 2. STATS GRID ---
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    state.stats.forEach { stat ->
                        StatCard(stat, Modifier.weight(1f))
                    }
                }
            }

            // --- 3. QUICK ACCESS ---
            item {
                Text(
                    "Quick Access",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                QuickAccessGrid(navController)
            }

            // --- 4. AI ELIGIBILITY CHECKER ---
            item {
                EligibilityCard(
                    isExpanded = showEligibility,
                    onToggle = { showEligibility = !showEligibility },
                    services = state.eligibleServices,
                    onServiceClick = onServiceClick
                )
            }

            // --- 5. RECENT ACTIVITY ---
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Recent Activity", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    TextButton(onClick = { /* Nav to History */ }) {
                        Text("View All")
                    }
                }
                ActivityList(state.activities)
            }

            // Spacer for bottom nav
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

// --- SUB-COMPONENTS (Kept in same file for brevity, move to components/ later) ---

@Composable
fun HeroSection(userName: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1E3A8A), Color(0xFF1E40AF)) // Blue 900 -> 800
                )
            )
            .padding(24.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = Color.White.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Icon(Icons.Filled.Stars, null, tint = Color.White, modifier = Modifier.padding(4.dp).size(16.dp))
                }
                Text("Verified Citizen", color = Color.White.copy(alpha = 0.9f), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Welcome back, $userName.", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Your personalized government services dashboard.",
                color = Color(0xFFDBEAFE), // Blue 100
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun StatCard(stat: com.example.civiq.data.repository.DashboardStat, modifier: Modifier = Modifier) {
    val (icon, color) = when (stat.type) {
        StatType.APPLICATIONS -> Icons.Outlined.Description to Color(0xFF3B82F6)
        StatType.TIME_SAVED -> Icons.Outlined.Schedule to Color(0xFF22C55E)
        StatType.SERVICES_USED -> Icons.Outlined.TrendingUp to Color(0xFFA855F7)
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier.height(140.dp) // Fixed height for alignment
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Surface(color = color.copy(alpha = 0.1f), shape = RoundedCornerShape(8.dp)) {
                Icon(icon, null, tint = color, modifier = Modifier.padding(8.dp).size(20.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(stat.value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
            Text(stat.label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun QuickAccessGrid(navController: NavController) {
    val items = listOf(
        Triple("Services", Icons.Filled.GridView, Color(0xFF3B82F6)),
        Triple("Documents", Icons.Filled.Description, Color(0xFFA855F7)),
        Triple("Assistant", Icons.Filled.Chat, Color(0xFF22C55E)),
        Triple("Profile", Icons.Filled.Person, Color(0xFFF59E0B))
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items.forEach { (label, icon, color) ->
            Card(
                modifier = Modifier.weight(1f).clickable {
                    // Handle nav here
                },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        color = color.copy(alpha = 0.1f),
                        shape = CircleShape,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(icon, null, tint = color)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun EligibilityCard(
    isExpanded: Boolean,
    onToggle: () -> Unit,
    services: List<com.example.civiq.data.repository.EligibleService>,
    onServiceClick: (ServiceType) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White) // Simplify gradient for now
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.AutoAwesome, null, tint = Color(0xFF7C3AED)) // Purple
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("AI Eligibility Checker", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("Discover services you qualify for", fontSize = 12.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onToggle,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5))
            ) {
                Text(if (isExpanded) "Hide Results" else "Check My Eligibility")
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    services.forEach { service ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFF0FDF4), RoundedCornerShape(8.dp)) // Green 50
                                .clickable { onServiceClick(service.type) }
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(service.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text(service.reason, fontSize = 12.sp, color = Color(0xFF15803D)) // Green 700
                            }
                            Icon(Icons.Default.ChevronRight, null, tint = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ActivityList(activities: List<com.example.civiq.data.repository.ActivityItem>) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column {
            activities.forEachIndexed { index, activity ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val color = when(activity.status) {
                        "Completed" -> Color(0xFF22C55E)
                        "In Progress" -> Color(0xFF3B82F6)
                        else -> Color(0xFFF59E0B)
                    }

                    Surface(color = color, shape = CircleShape, modifier = Modifier.size(8.dp)) {}
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(activity.title, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                        Text(activity.status, fontSize = 12.sp, color = Color.Gray)
                    }
                    Text(activity.date.split(",")[0], fontSize = 12.sp, color = Color.Gray)
                }
                if (index < activities.size - 1) {
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                }
            }
        }
    }
}