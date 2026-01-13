package com.example.civiq.ui.history

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.data.model.HistoryRepository
import com.example.civiq.data.model.StepState
import com.example.civiq.data.model.TimelineStep

@Composable
fun ApplicationDetailScreen(
    applicationId: String,
    navController: NavController
) {
    val steps = remember { HistoryRepository.getDetail(applicationId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Application Status",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                backgroundColor = Color(0xFFF8FAFC),
                elevation = 0.dp
            )
        },
        backgroundColor = Color(0xFFF8FAFC)
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // HEADER CARD
            item {
                Card(
                    backgroundColor = Color(0xFF1E3A8A),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = 4.dp
                ) {
                    Column(Modifier.padding(20.dp)) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    "Passport Renewal",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                                Text(
                                    "ID: $applicationId",
                                    color = Color(0xFFBFDBFE),
                                    fontSize = 14.sp
                                )
                            }

                            Surface(
                                color = Color.White.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Text(
                                    "In Progress",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(
                                        horizontal = 10.dp,
                                        vertical = 4.dp
                                    )
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Outlined.Schedule,
                                contentDescription = null,
                                tint = Color(0xFFBFDBFE),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Est. Completion: Nov 15, 2023",
                                color = Color(0xFFBFDBFE),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }

            // TIMELINE
            item {
                Text(
                    "Timeline",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )

                Spacer(Modifier.height(16.dp))

                Card(backgroundColor = Color.White) {
                    Column(Modifier.padding(24.dp)) {
                        steps.forEachIndexed { index, step ->
                            TimelineItem(
                                step = step,
                                isLast = index == steps.lastIndex
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TimelineItem(
    step: TimelineStep,
    isLast: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(32.dp)
        ) {

            val (borderColor, iconColor, showCheck) = when (step.state) {
                StepState.DONE ->
                    Triple(Color(0xFF22C55E), Color(0xFF22C55E), true)

                StepState.CURRENT ->
                    Triple(Color(0xFF1E3A8A), Color(0xFF1E3A8A), false)

                StepState.PENDING ->
                    Triple(Color(0xFFCBD5E1), Color(0xFFCBD5E1), false)
            }

            Box(
                modifier = Modifier
                    .size(24.dp)
                    .border(2.dp, borderColor, CircleShape)
                    .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                when {
                    showCheck -> Icon(
                        Icons.Default.Check,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(14.dp)
                    )

                    step.state == StepState.CURRENT ->
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(iconColor, CircleShape)
                        )
                }
            }

            if (!isLast) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(2.dp)
                        .background(Color(0xFFE2E8F0))
                )
            }
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.padding(
                bottom = if (isLast) 0.dp else 32.dp
            )
        ) {
            Text(
                step.title,
                fontWeight = FontWeight.Bold,
                color = if (step.state == StepState.PENDING)
                    Color.Gray
                else
                    Color(0xFF0F172A)
            )
            Text(
                step.date,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
