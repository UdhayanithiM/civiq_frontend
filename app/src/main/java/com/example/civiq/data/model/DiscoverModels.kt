package com.example.civiq.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*

data class TrendingService(
    val title: String,
    val category: String,
    val users: String,
    val trend: String,
    val iconEmoji: String,
    val colorStart: Long,
    val colorEnd: Long,
    val serviceId: String
)

data class QuickAction(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val colorStart: Long,
    val colorEnd: Long,
    val route: String
)

data class TipGuide(
    val title: String,
    val readTime: String,
    val category: String,
    val icon: ImageVector
)

data class SuccessStory(
    val name: String,
    val service: String,
    val quote: String,
    val avatarEmoji: String,
    val rating: Int
)

object DiscoverRepository {

    fun getTrending() = listOf(
        TrendingService("Passport Renewal", "Travel", "2.3k", "+45%", "🛂", 0xFF3B82F6, 0xFF2563EB, "passport"),
        TrendingService("Small Business Grant", "Business", "1.8k", "+38%", "💼", 0xFFA855F7, 0xFF9333EA, "business-license"),
        TrendingService("Property Tax Relief", "Housing", "1.5k", "+32%", "🏠", 0xFF22C55E, 0xFF16A34A, "property-tax"),
        TrendingService("Healthcare Subsidy", "Health", "1.2k", "+28%", "❤️", 0xFFEF4444, 0xFFDC2626, "medicaid")
    )

    fun getQuickActions() = listOf(
        QuickAction("Fee Calculator", "Estimate costs", Icons.Default.Calculate, 0xFF3B82F6, 0xFF06B6D4, "fee_calculator"),
        QuickAction("Office Locator", "Find nearby", Icons.Default.Place, 0xFF22C55E, 0xFF10B981, "office_locator"),
        QuickAction("AI Assistant", "Get help", Icons.Default.AutoAwesome, 0xFFA855F7, 0xFFEC4899, "chat"),
        QuickAction("Eligibility", "Check status", Icons.Default.FactCheck, 0xFFF59E0B, 0xFFF97316, "eligibility_check/PASSPORT") // Default to passport or generic
    )

    fun getTips() = listOf(
        TipGuide("How to Renew Your Passport Online", "5 min read", "Guide", Icons.Default.MenuBook),
        TipGuide("Top 10 Tax Deductions", "8 min read", "Tips", Icons.Default.Lightbulb),
        TipGuide("Understanding Benefits", "6 min read", "Guide", Icons.Default.Security)
    )

    fun getStories() = listOf(
        SuccessStory("Sarah M.", "Small Business Grant", "Got approved in 3 weeks! The AI assistant made it easy.", "👩‍💼", 5),
        SuccessStory("John D.", "Passport Renewal", "Renewed entirely online. Saved me hours.", "👨‍💻", 5)
    )
}