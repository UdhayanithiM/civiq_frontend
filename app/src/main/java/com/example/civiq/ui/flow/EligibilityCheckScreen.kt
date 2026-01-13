package com.example.civiq.ui.flow

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.HelpOutline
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
import com.example.civiq.ui.navigation.ServiceType
import com.example.civiq.viewmodel.EligibilityEffect
import com.example.civiq.viewmodel.EligibilityViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun EligibilityCheckScreen(
    serviceType: ServiceType,
    onBack: () -> Unit,
    onNavigateToResult: () -> Unit,
    viewModel: EligibilityViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(serviceType) {
        viewModel.loadQuestions(serviceType)
    }

    LaunchedEffect(Unit) {
        viewModel.effect.collectLatest { effect ->
            if (effect is EligibilityEffect.NavigateToResult) {
                onNavigateToResult()
            }
        }
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, null)
                }
                Text(
                    "Step ${state.currentIndex + 1} of ${state.questions.size}",
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )
                IconButton(onClick = { }) {
                    Icon(Icons.Default.HelpOutline, null)
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
        ) {

            val animatedProgress by animateFloatAsState(
                targetValue = state.progress,
                animationSpec = tween(500),
                label = "progress"
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFFE2E8F0))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(animatedProgress)
                        .background(Color(0xFF1E3A8A))
                )
            }

            Spacer(Modifier.height(32.dp))

            AnimatedContent(
                targetState = state.currentIndex,
                transitionSpec = {
                    slideInHorizontally { it } + fadeIn() togetherWith
                            slideOutHorizontally { -it } + fadeOut()
                },
                label = "QuestionTransition"
            ) { index ->

                if (state.questions.isNotEmpty() && index < state.questions.size) {
                    val question = state.questions[index]

                    Column {
                        Text(
                            question.text,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(32.dp))

                        question.options.forEach { option ->
                            OptionButton(
                                text = option,
                                isSelected = state.answers[index] == option,
                                onClick = { viewModel.submitAnswer(option) }
                            )
                            Spacer(Modifier.height(12.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            Text(
                "Your answers help us determine the correct form for you.",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                color = Color.Gray,
                fontSize = 12.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun OptionButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (isSelected) Color(0xFF1E3A8A) else Color(0xFFE2E8F0)
    val bgColor = if (isSelected) Color(0xFFEFF6FF) else Color.White
    val textColor = if (isSelected) Color(0xFF1E3A8A) else Color(0xFF334155)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(2.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        color = bgColor
    ) {
        Text(
            text,
            modifier = Modifier.padding(16.dp),
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = textColor
        )
    }
}
