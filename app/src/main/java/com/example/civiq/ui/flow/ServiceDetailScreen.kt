package com.example.civiq.ui.flow

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.civiq.data.model.ServiceData
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader
import com.example.civiq.ui.navigation.ServiceType
import com.example.civiq.viewmodel.ServiceDetailViewModel

@Composable
fun ServiceDetailScreen(
    navController: NavController,
    serviceType: ServiceType,
    onStartEligibility: () -> Unit,
    viewModel: ServiceDetailViewModel = viewModel()
) {
    val service by viewModel.service.collectAsState()

    LaunchedEffect(serviceType) {
        viewModel.loadService(serviceType)
    }

    Scaffold(
        topBar = {
            AppHeader(
                navController = navController,
                title = "Service Details",
                showBack = true
            )
        },
        bottomBar = {
            ServiceBottomBar(
                onChat = { },
                onApply = onStartEligibility
            )
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        if (service == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        ServiceDetailContent(
            service = service!!,
            padding = padding,
            onStartEligibility = onStartEligibility
        )
    }
}

@Composable
private fun ServiceDetailContent(
    service: ServiceData,
    padding: PaddingValues,
    onStartEligibility: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
    ) {

        // HERO
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                AppColors.Blue900,
                                AppColors.Blue900.copy(alpha = 0.85f)
                            )
                        )
                    )
            )
        }

        item {
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .offset(y = (-60).dp)
            ) {

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                service.department,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = AppColors.Blue900
                            )

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Star, null, tint = Color(0xFFF59E0B))
                                Spacer(Modifier.width(4.dp))
                                Text(service.rating, fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(Modifier.height(12.dp))
                        Text(service.title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text(service.description, color = AppColors.Slate600)

                        Spacer(Modifier.height(24.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            InfoBox(Icons.Default.Schedule, "Time", service.time, Modifier.weight(1f))
                            InfoBox(Icons.Default.AttachMoney, "Fee", service.fee, Modifier.weight(1f))
                            InfoBox(Icons.Default.Language, "Mode", service.mode, Modifier.weight(1f))
                        }

                        Spacer(Modifier.height(24.dp))
                        Button(
                            onClick = onStartEligibility,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.Blue900)
                        ) {
                            Text("Check Eligibility")
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))
                Text("Overview", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(service.overview, color = AppColors.Slate600)

                Spacer(Modifier.height(24.dp))
                Text("Requirements", fontSize = 18.sp, fontWeight = FontWeight.Bold)

                service.requirements.forEach { req ->
                    Row(
                        modifier = Modifier.padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.VerifiedUser, null, tint = Color(0xFF22C55E))
                        Spacer(Modifier.width(12.dp))
                        Text(req)
                    }
                }

                Spacer(Modifier.height(100.dp))
            }
        }
    }
}

@Composable
private fun InfoBox(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = AppColors.Slate100
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, null, tint = AppColors.Slate500)
            Spacer(Modifier.height(4.dp))
            Text(label, fontSize = 12.sp, color = AppColors.Slate500)
            Text(value, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ServiceBottomBar(
    onChat: () -> Unit,
    onApply: () -> Unit
) {
    Surface(shadowElevation = 16.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = onChat,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Slate100,
                    contentColor = AppColors.Blue900
                )
            ) {
                Text("Ask AI")
            }
            Button(
                onClick = onApply,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.Blue900)
            ) {
                Text("Apply Now")
            }
        }
    }
}
