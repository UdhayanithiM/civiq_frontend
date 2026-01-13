package com.example.civiq.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun SavedServicesScreen(navController: NavController) {
    val saved = UserFeaturesRepository.getSavedServices()

    Scaffold(
        topBar = {
            // FIXED: Using Shared AppHeader
            AppHeader(navController = navController, title = "Saved Services", showBack = true)
        },
        containerColor = AppColors.Slate100
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(saved) { item ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(item.title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AppColors.Slate900)
                                Text(item.dept, fontSize = 12.sp, color = AppColors.Slate500)
                            }
                            IconButton(onClick = { /* Delete logic */ }) {
                                Icon(Icons.Default.Delete, null, tint = AppColors.Slate500)
                            }
                        }

                        if (item.deadline != "None") {
                            Surface(
                                color = Color(0xFFFFF7ED), // Amber 50
                                shape = RoundedCornerShape(4.dp),
                                modifier = Modifier.padding(vertical = 8.dp)
                            ) {
                                Text(
                                    "Deadline: ${item.deadline}",
                                    color = Color(0xFF9A3412), // Amber 800
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        } else {
                            Spacer(modifier = Modifier.height(12.dp))
                        }

                        Button(
                            onClick = { /* Nav to Detail */ },
                            modifier = Modifier.fillMaxWidth().height(40.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AppColors.Blue50,
                                contentColor = AppColors.Blue900
                            ),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("Continue Application", fontSize = 13.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(Icons.Default.ArrowForward, null, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }
        }
    }
}