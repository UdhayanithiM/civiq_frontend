package com.example.civiq.ui.services

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.data.model.AdvancedRepository
import com.example.civiq.data.model.SpecialService
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader

@Composable
fun SpecializedServicesScreen(navController: NavController) {
    val services = AdvancedRepository.getSpecialServices()
    var selectedFilter by remember { mutableStateOf("All") }

    val filters = listOf(
        "All", "Seniors", "Students", "Farmers", "Business", "Women", "Health"
    )

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Specialized Services",
                showBack = true
            )
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            /* ---------- Search & Filters ---------- */
            Column(modifier = Modifier.padding(16.dp)) {

                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Search services...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                ScrollableTabRow(
                    selectedTabIndex = filters.indexOf(selectedFilter),
                    edgePadding = 0.dp,
                    containerColor = Color.Transparent,
                    divider = {},
                    indicator = {}
                ) {
                    filters.forEach { filter ->
                        val isSelected = selectedFilter == filter

                        SuggestionChip(
                            onClick = { selectedFilter = filter },
                            label = {
                                Text(
                                    filter,
                                    color = if (isSelected) Color.White else Color.Gray
                                )
                            },
                            colors = SuggestionChipDefaults.suggestionChipColors(
                                containerColor = if (isSelected)
                                    AppColors.Blue600
                                else
                                    Color.White
                            ),
                            border = null,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }
                }
            }

            /* ---------- Services List ---------- */
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    services.filter {
                        selectedFilter == "All" || it.category == selectedFilter
                    }
                ) { service ->
                    SpecialServiceCard(service)
                }
            }
        }
    }
}

@Composable
fun SpecialServiceCard(service: SpecialService) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.height(IntrinsicSize.Min)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(4.dp)
                    .background(AppColors.Blue500)
            )

            Column(modifier = Modifier.padding(16.dp)) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                service.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            if (service.isPopular) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    color = Color(0xFFFEF3C7),
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(horizontal = 4.dp)
                                    ) {
                                        Icon(
                                            Icons.Default.Star,
                                            null,
                                            tint = Color(0xFFD97706),
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Text(
                                            "Popular",
                                            fontSize = 10.sp,
                                            color = Color(0xFF92400E)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            service.desc,
                            fontSize = 14.sp,
                            color = Color.Gray,
                            maxLines = 2
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row {
                        Surface(
                            color = Color(0xFFF3F4F6),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                service.category,
                                fontSize = 12.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(
                                    horizontal = 6.dp,
                                    vertical = 2.dp
                                )
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            "⏱ ${service.processingTime}",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }

                    Icon(
                        Icons.Default.ChevronRight,
                        null,
                        tint = Color.Gray
                    )
                }
            }
        }
    }
}
