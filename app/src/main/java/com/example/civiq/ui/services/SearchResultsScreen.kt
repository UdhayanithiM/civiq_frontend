package com.example.civiq.ui.services

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.civiq.data.model.CatalogRepository
import com.example.civiq.data.model.CatalogService
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.BottomNavBar
import com.example.civiq.ui.navigation.Screen
import com.example.civiq.ui.navigation.ServiceType
import com.example.civiq.viewmodel.SearchViewModel

@Composable
fun SearchResultsScreen(
    categoryName: String,
    navController: NavController,
    viewModel: SearchViewModel = viewModel()
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()

    // Determine initial list (Category or Search)
    val displayList = remember(categoryName, searchResults, searchQuery) {
        if (searchQuery.isNotEmpty()) searchResults
        else if (categoryName == "All") CatalogRepository.getCategories().flatMap { it.services }
        else CatalogRepository.getCategories().find { it.title == categoryName }?.services ?: emptyList()
    }

    Scaffold(
        topBar = {
            // Custom Top Bar with Search Input
            Surface(shadowElevation = 3.dp, color = Color.White) {
                Column(Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, "Back", tint = AppColors.Slate600)
                        }

                        // Search Input
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = viewModel::onQueryChange,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp),
                            placeholder = {
                                Text(
                                    "Search ${if(categoryName == "All") "services" else categoryName}...",
                                    color = AppColors.Slate500,
                                    fontSize = 14.sp
                                )
                            },
                            leadingIcon = { Icon(Icons.Default.Search, null, tint = AppColors.Slate500) },
                            shape = RoundedCornerShape(24.dp), // Modern Pill Shape
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = AppColors.Slate100,
                                unfocusedContainerColor = AppColors.Slate100,
                                focusedBorderColor = Color.Transparent,
                                unfocusedBorderColor = Color.Transparent
                            ),
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
            }
        },
        bottomBar = { BottomNavBar(navController) },
        containerColor = AppColors.Slate50 // Matches React bg-slate-50
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Results Header
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        if (searchQuery.isNotEmpty()) "Search Results" else "$categoryName Services",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = AppColors.Slate900
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(color = AppColors.Slate200, shape = RoundedCornerShape(4.dp)) {
                        Text(
                            "${displayList.size} found",
                            fontSize = 12.sp,
                            color = AppColors.Slate600,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            if (displayList.isEmpty()) {
                item {
                    EmptySearchState()
                }
            } else {
                items(displayList) { service ->
                    ServiceListItem(service) {
                        // Navigate to Detail
                        if (service.serviceId != null) {
                            navController.navigate(Screen.ServiceDetail.createRoute(service.serviceId))
                        } else {
                            navController.navigate(Screen.ServiceDetail.createRoute(ServiceType.PASSPORT))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ServiceListItem(service: CatalogService, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(service.title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AppColors.Slate900)
                    }

                    if (service.popular) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(color = AppColors.Blue50, shape = RoundedCornerShape(4.dp)) {
                            Text(
                                "Popular",
                                fontSize = 10.sp,
                                color = AppColors.Blue900,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Tag
                    Surface(
                        color = AppColors.Slate100,
                        shape = RoundedCornerShape(4.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, AppColors.Slate200)
                    ) {
                        Text(
                            service.type,
                            fontSize = 11.sp,
                            color = AppColors.Slate600,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Icon(Icons.Default.ChevronRight, null, tint = AppColors.Slate200)
            }

            Spacer(modifier = Modifier.height(12.dp))
            Divider(color = AppColors.Slate100)
            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.AccessTime, null, modifier = Modifier.size(14.dp), tint = AppColors.Slate500)
                Spacer(modifier = Modifier.width(4.dp))
                Text(service.time, fontSize = 12.sp, color = AppColors.Slate600)

                Spacer(modifier = Modifier.width(16.dp))

                Icon(Icons.Outlined.AttachMoney, null, modifier = Modifier.size(14.dp), tint = AppColors.Slate500)
                Spacer(modifier = Modifier.width(4.dp))
                Text(service.fee, fontSize = 12.sp, color = AppColors.Slate600)
            }
        }
    }
}

@Composable
fun EmptySearchState() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.Search, null, tint = AppColors.Slate200, modifier = Modifier.size(64.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("No services found", fontWeight = FontWeight.Bold, color = AppColors.Slate900, fontSize = 16.sp)
        Text("Try adjusting your search terms", fontSize = 14.sp, color = AppColors.Slate500)
    }
}