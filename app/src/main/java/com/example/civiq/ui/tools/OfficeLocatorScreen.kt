package com.example.civiq.ui.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader

data class OfficeLocation(
    val name: String,
    val dist: String,
    val isOpen: Boolean,
    val time: String
)

@Composable
fun OfficeLocatorScreen(navController: NavController) {
    val locations = listOf(
        OfficeLocation("Downtown Passport Agency", "0.8 mi", true, "Closes 5 PM"),
        OfficeLocation("Main Post Office", "1.2 mi", true, "Closes 6 PM"),
        OfficeLocation("County Clerk Office", "2.5 mi", false, "Opens 9 AM")
    )

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Find Office",
                showBack = true
            )
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            /* ---------- Map Placeholder ---------- */
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.Slate200),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.Map,
                        null,
                        tint = AppColors.Slate400,
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        "Map View",
                        fontWeight = FontWeight.Medium,
                        color = AppColors.Slate500
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Nearby Locations",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = AppColors.Slate900
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(locations) { loc ->
                    OfficeCard(loc)
                }
            }
        }
    }
}

@Composable
private fun OfficeCard(loc: OfficeLocation) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    loc.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    loc.dist,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    if (loc.isOpen) "Open" else "Closed",
                    color = if (loc.isOpen) AppColors.Green600 else AppColors.Red600,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    " • ${loc.time}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { /* launch maps */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Slate200,
                    contentColor = AppColors.Slate900
                ),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(Icons.Default.Navigation, null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Get Directions", fontSize = 13.sp)
            }
        }
    }
}
