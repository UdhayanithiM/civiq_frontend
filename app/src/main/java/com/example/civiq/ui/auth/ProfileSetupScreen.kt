package com.example.civiq.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSetupScreen(navController: NavController) {
    // --- State Variables ---
    var selectedLocation by remember { mutableStateOf("") }
    var locationExpanded by remember { mutableStateOf(false) }

    var selectedLanguage by remember { mutableStateOf("English") }

    // Multi-select for interests
    val selectedInterests = remember { mutableStateListOf<String>() }

    // --- Mock Data ---
    val cities = listOf(
        "New Delhi", "Mumbai", "Bangalore", "Chennai", "Hyderabad",
        "Kolkata", "Pune", "Ahmedabad", "Jaipur", "Lucknow"
    )

    val languages = listOf(
        "English", "Hindi", "Tamil", "Telugu", "Kannada",
        "Malayalam", "Marathi", "Bengali", "Gujarati"
    )

    val interestsList = listOf(
        "Health", "Education", "Transport", "Business",
        "Housing", "Legal", "Tax", "Immigration"
    )

    Scaffold(containerColor = AppColors.Slate100) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()), // Make screen scrollable
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // --- Header ---
            Column {
                Text(
                    "Personalize Experience",
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = AppColors.Slate900
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Help us serve you better by setting up your preferences.",
                    fontSize = 16.sp,
                    color = AppColors.Slate500
                )
            }

            // --- 1. Location (Dropdown) ---
            SetupCard(
                title = "Location",
                icon = Icons.Default.Place,
                iconColor = AppColors.Blue900,
                bgColor = AppColors.Blue50
            ) {
                ExposedDropdownMenuBox(
                    expanded = locationExpanded,
                    onExpandedChange = { locationExpanded = !locationExpanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedLocation,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Select City / District") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = locationExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )
                    ExposedDropdownMenu(
                        expanded = locationExpanded,
                        onDismissRequest = { locationExpanded = false }
                    ) {
                        cities.forEach { city ->
                            DropdownMenuItem(
                                text = { Text(city) },
                                onClick = {
                                    selectedLocation = city
                                    locationExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            // --- 2. Language (Horizontal Scroll) ---
            SetupCard(
                title = "Language",
                icon = Icons.Default.Language,
                iconColor = AppColors.Green600,
                bgColor = Color(0xFFDCFCE7)
            ) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(languages) { lang ->
                        val isSelected = selectedLanguage == lang
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedLanguage = lang },
                            label = { Text(lang) },
                            leadingIcon = if (isSelected) {
                                { Icon(Icons.Default.Check, null, modifier = Modifier.size(16.dp)) }
                            } else null,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = AppColors.Green600.copy(alpha = 0.2f),
                                selectedLabelColor = AppColors.Green600
                            )
                        )
                    }
                }
            }

            // --- 3. Interests (Multi-select Grid/Row) ---
            SetupCard(
                title = "Interests",
                icon = Icons.Default.Favorite,
                iconColor = Color(0xFF9333EA), // Purple 600
                bgColor = Color(0xFFF3E8FF)
            ) {
                Text(
                    "Select topics you care about:",
                    fontSize = 12.sp,
                    color = AppColors.Slate500,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Simple FlowLayout alternative using Rows
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    interestsList.chunked(3).forEach { rowItems ->
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            rowItems.forEach { interest ->
                                val isSelected = selectedInterests.contains(interest)
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        if (isSelected) selectedInterests.remove(interest)
                                        else selectedInterests.add(interest)
                                    },
                                    label = { Text(interest) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = Color(0xFF9333EA).copy(alpha = 0.2f),
                                        selectedLabelColor = Color(0xFF7E22CE)
                                    )
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // --- Finish Button ---
            Button(
                onClick = {
                    // Navigate to Home and clear back stack so user can't go back to setup
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.ProfileSetup.route) { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.Blue900),
                shape = RoundedCornerShape(8.dp),
                enabled = selectedLocation.isNotEmpty() // Force location selection
            ) {
                Text("Complete Setup", fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun SetupCard(
    title: String,
    icon: ImageVector,
    iconColor: Color,
    bgColor: Color,
    content: @Composable () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = bgColor,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(icon, null, tint = iconColor, modifier = Modifier.size(20.dp))
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AppColors.Slate900)
            }
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}