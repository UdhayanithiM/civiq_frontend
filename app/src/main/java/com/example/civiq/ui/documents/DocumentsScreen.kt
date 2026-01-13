package com.example.civiq.ui.documents

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.example.civiq.data.model.DocStatus
import com.example.civiq.data.model.DocType
import com.example.civiq.data.model.DocumentItem
import com.example.civiq.ui.components.*
import com.example.civiq.viewmodel.DocumentsViewModel

@Composable
fun DocumentsScreen(
    navController: NavController,
    viewModel: DocumentsViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Documents",
                showBack = true
            )
        },
        bottomBar = {
            BottomNavBar(navController)
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            // 🔍 Search Bar
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = viewModel::onSearch,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Search documents...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = AppColors.Blue900,
                    unfocusedBorderColor = AppColors.Slate200
                )
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(state.filteredDocuments) { doc ->
                    DocumentCard(doc)
                }
            }
        }
    }
}

@Composable
fun DocumentCard(doc: DocumentItem) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    color = AppColors.Slate100,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = when (doc.type) {
                                DocType.IDENTITY -> Icons.Default.Badge
                                DocType.FINANCE -> Icons.Default.CreditCard
                                DocType.TRAVEL -> Icons.Default.Flight
                                else -> Icons.Default.Description
                            },
                            contentDescription = null,
                            tint = AppColors.Slate600
                        )
                    }
                }

                Icon(Icons.Default.MoreVert, null, tint = AppColors.Slate500)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(doc.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(
                doc.number,
                fontSize = 12.sp,
                color = AppColors.Slate500
            )

            Spacer(modifier = Modifier.height(12.dp))
            Divider(color = AppColors.Slate200)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                DocStatusBadge(doc.status)
                Icon(Icons.Default.Visibility, null, tint = AppColors.Slate500, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
fun DocStatusBadge(status: DocStatus) {
    val (text, fg, bg) = when (status) {
        DocStatus.VERIFIED -> Triple("Verified", AppColors.Green600, Color(0xFFDCFCE7))
        DocStatus.PENDING -> Triple("Pending", Color(0xFFCA8A04), Color(0xFFFEF9C3))
        DocStatus.EXPIRED -> Triple("Expired", Color(0xFFDC2626), Color(0xFFFEE2E2))
    }

    Surface(color = bg, shape = RoundedCornerShape(6.dp)) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (status == DocStatus.VERIFIED) {
                Icon(Icons.Default.CheckCircle, null, tint = fg, modifier = Modifier.size(12.dp))
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(text, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = fg)
        }
    }
}
