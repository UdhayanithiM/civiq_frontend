package com.example.civiq.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

// --- AI Recommendations ---
data class RecommendationItem(
    val title: String,
    val desc: String,
    val priority: String, // High, Medium, Low
    val color: Color
)

// --- Process Steps ---
data class ProcessStep(
    val title: String,
    val desc: String,
    val status: String // current, pending, done
)

// --- Estimates (Timeline/Cost) ---
data class EstimateItem(
    val label: String,
    val value: String,
    val isHighlight: Boolean = false
)

object AdvancedFlowRepository {

    fun getRecommendations() = listOf(
        RecommendationItem("Voter Registration Update", "Election coming up in your district", "High", Color(0xFFEF4444)),
        RecommendationItem("Vehicle Emission Test", "Due in 30 days", "Medium", Color(0xFFF59E0B)),
        RecommendationItem("Local Library Card", "Access free digital resources", "Low", Color(0xFF3B82F6))
    )

    fun getProcessSteps() = listOf(
        ProcessStep("Fill Application", "Complete form DS-82 online or print it", "current"),
        ProcessStep("Gather Documents", "Photo, old passport, fee check", "pending"),
        ProcessStep("Mail Package", "Use USPS Priority Mail with tracking", "pending"),
        ProcessStep("Track Status", "Wait 4-6 weeks for processing", "pending"),
        ProcessStep("Receive Passport", "New passport mailed to your address", "pending")
    )

    fun getTimeEstimates() = listOf(
        EstimateItem("Standard Processing", "6-8 Weeks"),
        EstimateItem("Expedited Processing", "2-3 Weeks", true),
        EstimateItem("Mailing Time", "2 Weeks")
    )

    fun getCostEstimates() = listOf(
        EstimateItem("Application Fee", "$130.00"),
        EstimateItem("Execution Fee", "$35.00")
    )
}