package com.example.civiq.ui.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
fun LanguageSelectScreen(
    navController: NavController
) {
    val languages = UserFeaturesRepository.getLanguages()
    var selected by remember { mutableStateOf("English") }

    Scaffold(
        topBar = {
            // ✅ FIX: Use shared AppHeader
            AppHeader(
                navController = navController,
                title = "Language",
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(languages) { lang ->
                val isSelected = selected == lang.name

                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) AppColors.Blue900 else Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        if (isSelected) 4.dp else 1.dp
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selected = lang.name }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = lang.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = if (isSelected) Color.White else AppColors.Slate900
                            )
                            Text(
                                text = lang.nativeName,
                                fontSize = 12.sp,
                                color = if (isSelected) Color(0xFFBFDBFE)
                                else Color.Gray
                            )
                        }

                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}
