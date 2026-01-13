package com.example.civiq.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppStatus {
    IN_PROGRESS, COMPLETED, ACTION_REQUIRED
}

data class ApplicationHistoryItem(
    val id: String,
    val title: String,
    val status: AppStatus,
    val date: String,
    val icon: ImageVector,
    val color: Color,
    val bgColor: Color
)

data class TimelineStep(
    val title: String,
    val date: String,
    val state: StepState
)

enum class StepState { DONE, CURRENT, PENDING }

object HistoryRepository {

    fun getHistory() = listOf(
        ApplicationHistoryItem(
            id = "APP-2023-8921",
            title = "Passport Renewal",
            status = AppStatus.IN_PROGRESS,
            date = "Oct 24, 2023",
            icon = Icons.Outlined.Schedule,
            color = Color(0xFF2563EB), // Blue 600
            bgColor = Color(0xFFEFF6FF) // Blue 50
        ),
        ApplicationHistoryItem(
            id = "TX-9921-002",
            title = "Property Tax",
            status = AppStatus.COMPLETED,
            date = "Sep 12, 2023",
            icon = Icons.Outlined.CheckCircle,
            color = Color(0xFF16A34A), // Green 600
            bgColor = Color(0xFFF0FDF4) // Green 50
        ),
        ApplicationHistoryItem(
            id = "BP-112-334",
            title = "Building Permit",
            status = AppStatus.ACTION_REQUIRED,
            date = "Aug 05, 2023",
            icon = Icons.Outlined.Warning,
            color = Color(0xFFD97706), // Amber 600
            bgColor = Color(0xFFFFFBEB) // Amber 50
        )
    )

    fun getDetail(id: String) = listOf(
        TimelineStep("Application Submitted", "Oct 24, 10:23 AM", StepState.DONE),
        TimelineStep("Payment Processed", "Oct 24, 10:25 AM", StepState.DONE),
        TimelineStep("Document Review", "In Progress", StepState.CURRENT),
        TimelineStep("Final Approval", "Pending", StepState.PENDING)
    )
}