package com.example.civiq.ui.documents

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.UploadFile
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
import com.example.civiq.data.model.ChecklistItem
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.components.BottomNavBar
import com.example.civiq.viewmodel.DocumentsViewModel

@Composable
fun DocumentChecklistScreen(
    navController: NavController,
    viewModel: DocumentsViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val allChecked = state.checklist.all { it.isChecked }

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Required Documents",
                showBack = true
            )
        },
        bottomBar = {
            Surface(shadowElevation = 16.dp) {
                Button(
                    onClick = { /* Navigate to Process Flow */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.Blue900),
                    shape = RoundedCornerShape(8.dp),
                    enabled = allChecked
                ) {
                    Text("Continue to Process", fontSize = 16.sp)
                }
            }
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                "Please ensure you have all the following items ready before proceeding.",
                color = AppColors.Slate500,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            state.checklist.forEach { item ->
                ChecklistItemRow(
                    item = item,
                    onToggle = { viewModel.toggleChecklist(item.id) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun ChecklistItemRow(
    item: ChecklistItem,
    onToggle: () -> Unit
) {
    val borderColor = if (item.isChecked) AppColors.Blue900 else AppColors.Slate200
    val bgColor = if (item.isChecked) AppColors.Blue50 else Color.White

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .border(2.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable { onToggle() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Checkbox
        Box(
            modifier = Modifier
                .size(24.dp)
                .background(
                    if (item.isChecked) AppColors.Blue900 else Color.Transparent,
                    RoundedCornerShape(4.dp)
                )
                .border(
                    2.dp,
                    if (item.isChecked) AppColors.Blue900 else AppColors.Slate200,
                    RoundedCornerShape(4.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (item.isChecked) {
                Icon(
                    Icons.Default.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                item.title,
                fontWeight = FontWeight.Bold,
                color = if (item.isChecked) AppColors.Blue900 else AppColors.Slate900
            )
            Text(
                item.description,
                fontSize = 12.sp,
                color = AppColors.Slate500
            )
        }

        if (item.isChecked) {
            Surface(
                color = AppColors.Blue50,
                shape = CircleShape,
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Default.UploadFile,
                        contentDescription = null,
                        tint = AppColors.Blue900,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}
