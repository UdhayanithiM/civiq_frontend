package com.example.civiq.ui.services

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.components.BottomNavBar
import com.example.civiq.ui.navigation.Screen
import com.example.civiq.ui.navigation.ServiceType

// Data model for the Grid
data class CategoryItem(
    val name: String,
    val icon: ImageVector,
    val color: Color,
    val bg: Color,
    val count: Int
)

@Composable
fun ServicesScreen(navController: NavController) {
    Scaffold(
        topBar = {
            // Using the professional AppHeader
            AppHeader(navController = navController, title = "Services", showBack = false)
        },
        bottomBar = { BottomNavBar(navController) },
        containerColor = AppColors.Slate100
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // --- 1. Search Trigger (Optional but good UX) ---
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .clickable { navController.navigate(Screen.SearchResults.createRoute("All")) },
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Search, null, tint = AppColors.Slate500)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Search services...", color = AppColors.Slate500)
                    }
                }
            }

            // --- 2. Categories Grid ---
            item {
                Text(
                    "Browse Categories",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.Slate900,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                CategoryGrid(navController)
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // --- 3. Popular Services List ---
            item {
                Text(
                    "Popular Services",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.Slate900,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            item {
                PopularServiceItem(
                    "Driver's License Renewal",
                    ServiceType.DRIVER_LICENSE,
                    navController
                )
                PopularServiceItem(
                    "Property Tax Payment",
                    ServiceType.PROPERTY_TAX,
                    navController
                )
                PopularServiceItem(
                    "Birth Certificate Request",
                    ServiceType.BIRTH_CERTIFICATE,
                    navController
                )
                PopularServiceItem(
                    "Passport Renewal",
                    ServiceType.PASSPORT,
                    navController
                )
            }
        }
    }
}

@Composable
fun CategoryGrid(navController: NavController) {
    val categories = listOf(
        CategoryItem("Transport", Icons.Default.DirectionsCar, AppColors.Blue900, AppColors.Blue50, 12),
        CategoryItem("Housing", Icons.Default.Home, AppColors.Green600, Color(0xFFDCFCE7), 8),
        CategoryItem("Business", Icons.Default.Business, Color(0xFF6B21A8), Color(0xFFF3E8FF), 15),
        CategoryItem("Education", Icons.Default.School, Color(0xFFB45309), Color(0xFFFEF3C7), 6),
        CategoryItem("Health", Icons.Default.Favorite, Color(0xFF991B1B), Color(0xFFFEE2E2), 10),
        CategoryItem("Legal", Icons.Default.Gavel, AppColors.Slate600, AppColors.Slate100, 5),
        CategoryItem("Travel", Icons.Default.Flight, Color(0xFF0E7490), Color(0xFFCFFAFE), 4),
        CategoryItem("More", Icons.Default.GridView, AppColors.Slate500, AppColors.Slate100, 20)
    )

    // Using a column of rows to avoid nested scrolling issues in LazyColumn
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        categories.chunked(2).forEach { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                rowItems.forEach { item ->
                    CategoryCard(
                        item = item,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            // Navigate to Search Results filtered by this category
                            navController.navigate(Screen.SearchResults.createRoute(item.name))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryCard(
    item: CategoryItem,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(110.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Surface(
                color = item.bg,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(item.icon, null, tint = item.color, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(item.name, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AppColors.Slate900)
            Text("${item.count} Services", fontSize = 11.sp, color = AppColors.Slate500)
        }
    }
}

@Composable
fun PopularServiceItem(
    name: String,
    type: ServiceType,
    navController: NavController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable {
                navController.navigate(Screen.ServiceDetail.createRoute(type))
            },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(name, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = AppColors.Slate900)
            Text(
                "Apply",
                color = AppColors.Blue900,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
        }
    }
}