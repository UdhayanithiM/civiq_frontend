package com.example.civiq.ui.discover

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import androidx.navigation.NavController
import com.example.civiq.data.model.QuickAction
import com.example.civiq.data.model.SuccessStory
import com.example.civiq.data.model.TipGuide
import com.example.civiq.data.model.TrendingService
import com.example.civiq.ui.components.BottomNavBar
import com.example.civiq.ui.navigation.Screen
import com.example.civiq.viewmodel.DiscoverViewModel

@Composable
fun DiscoverScreen(
    navController: NavController,
    viewModel: DiscoverViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        bottomBar = { BottomNavBar(navController) },
        containerColor = Color(0xFFF8FAFC)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // --- Hero Section ---
            item { HeroSection() }

            // --- Trending ---
            item {
                SectionHeader("Trending Now", Icons.Default.TrendingUp, Color(0xFFA855F7))
                TrendingGrid(state.trending) { /* Nav to service */ }
            }

            // --- Quick Actions ---
            item {
                SectionHeader("Quick Actions", Icons.Default.Bolt, Color(0xFFF59E0B))
                QuickActionsGrid(state.actions) { route ->
                    // Handle special routes or navigation
                    if (route == "chat") navController.navigate(Screen.Chat.route)
                    // else navController.navigate(route)
                }
            }

            // --- Success Stories ---
            item {
                SectionHeader("Success Stories", Icons.Default.Star, Color(0xFFF59E0B))
                SuccessStoriesList(state.stories)
            }

            // --- Tips ---
            item {
                SectionHeader("Tips & Guides", Icons.Default.Lightbulb, Color(0xFFEAB308))
                TipsList(state.tips)
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun HeroSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF7C3AED), Color(0xFF2563EB), Color(0xFF06B6D4))
                )
            )
            .padding(24.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, null, tint = Color(0xFFFDE047))
                Spacer(modifier = Modifier.width(8.dp))
                Surface(color = Color.White.copy(alpha = 0.2f), shape = RoundedCornerShape(4.dp)) {
                    Text("Discover New Services", color = Color.White, fontSize = 10.sp, modifier = Modifier.padding(4.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Explore What's Trending", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Discover popular services, get personalized recommendations.", color = Color(0xFFDBEAFE), fontSize = 14.sp)
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { /* Nav to Search */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Search, null, tint = Color(0xFF7C3AED))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Search Services", color = Color(0xFF7C3AED))
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, icon: ImageVector, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 12.dp)) {
        Icon(icon, null, tint = color)
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
    }
}

@Composable
fun TrendingGrid(items: List<TrendingService>, onClick: (String) -> Unit) {
    // Simple 2x2 Grid using Column/Row for stability
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items.chunked(2).forEach { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                rowItems.forEach { item ->
                    TrendingCard(item, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun TrendingCard(item: TrendingService, modifier: Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(item.iconEmoji, fontSize = 24.sp)
                Surface(color = Color(0xFFDCFCE7), shape = RoundedCornerShape(4.dp)) {
                    Row(modifier = Modifier.padding(horizontal = 4.dp)) {
                        Icon(Icons.Default.TrendingUp, null, tint = Color(0xFF15803D), modifier = Modifier.size(12.dp))
                        Text(item.trend, fontSize = 10.sp, color = Color(0xFF15803D))
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(item.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, null, tint = Color.Gray, modifier = Modifier.size(12.dp))
                Text(item.users, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun QuickActionsGrid(items: List<QuickAction>, onClick: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items.forEach { action ->
            Card(
                modifier = Modifier.weight(1f).clickable { onClick(action.route) },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(1.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                Brush.linearGradient(listOf(Color(action.colorStart), Color(action.colorEnd))),
                                RoundedCornerShape(8.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(action.icon, null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(action.title, fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = androidx.compose.ui.text.style.TextAlign.Center, lineHeight = 14.sp)
                }
            }
        }
    }
}

@Composable
fun SuccessStoriesList(stories: List<SuccessStory>) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        stories.forEach { story ->
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(story.avatarEmoji, fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(story.name, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Row { repeat(story.rating) { Icon(Icons.Default.Star, null, tint = Color(0xFFF59E0B), modifier = Modifier.size(10.dp)) } }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("\"${story.quote}\"", fontSize = 12.sp, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic, color = Color.Gray)
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(color = Color(0xFFDBEAFE), shape = RoundedCornerShape(4.dp)) {
                        Text(story.service, fontSize = 10.sp, color = Color(0xFF1E3A8A), modifier = Modifier.padding(4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun TipsList(tips: List<TipGuide>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        tips.forEach { tip ->
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = Color(0xFFF3E8FF), shape = RoundedCornerShape(8.dp), modifier = Modifier.size(32.dp)) {
                        Box(contentAlignment = Alignment.Center) { Icon(tip.icon, null, tint = Color(0xFF9333EA)) }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(tip.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Text(tip.readTime, fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}