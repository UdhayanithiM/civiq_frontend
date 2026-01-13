package com.example.civiq.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*

// --- Profile Strength ---
data class ProfileTask(
    val id: String,
    val label: String,
    val desc: String,
    val isCompleted: Boolean,
    val icon: ImageVector,
    val benefit: String,
    val actionText: String
)

data class Achievement(
    val title: String,
    val desc: String,
    val isUnlocked: Boolean,
    val icon: ImageVector,
    val colorStart: Long,
    val colorEnd: Long
)

// --- Specialized Services ---
data class SpecialService(
    val id: String,
    val title: String,
    val desc: String,
    val category: String,
    val processingTime: String,
    val fee: String,
    val isPopular: Boolean,
    val eligibility: List<String>,
    val documents: List<String>,
    val benefits: List<String>,
    val process: List<String>
)

// --- Cross Department ---
data class DependencyItem(
    val title: String,
    val desc: String,
    val status: String, // VERIFIED, MANUAL
    val icon: ImageVector
)

object AdvancedRepository {

    fun getProfileTasks() = listOf(
        ProfileTask("basic", "Basic Info", "Name, DOB, Contact", true, Icons.Default.Person, "Required for all services", "Edit"),
        ProfileTask("email", "Email Verified", "Confirm email address", true, Icons.Default.Email, "Receive notifications", "Verify"),
        ProfileTask("phone", "Phone Verified", "Verify mobile number", true, Icons.Default.Phone, "Enable SMS alerts", "Verify"),
        ProfileTask("id", "ID Linked", "Government ID verification", true, Icons.Default.CreditCard, "Access secure services", "Link"),
        ProfileTask("address", "Address Added", "Residential address", false, Icons.Default.Place, "Location-based services", "Add"),
        ProfileTask("emergency", "Emergency Contact", "Trusted contact person", false, Icons.Default.Group, "Enhanced security", "Add")
    )

    fun getAchievements() = listOf(
        Achievement("Verified Citizen", "Complete basic verification", true, Icons.Default.VerifiedUser, 0xFF3B82F6, 0xFF2563EB),
        Achievement("Trusted Account", "Add emergency contact", false, Icons.Default.Verified, 0xFFA855F7, 0xFF9333EA),
        Achievement("Profile Master", "Complete all sections", false, Icons.Default.Star, 0xFFF59E0B, 0xFFD97706)
    )

    fun getSpecialServices() = listOf(
        SpecialService(
            "1", "Senior Citizen Pension", "Monthly pension support for citizens above 60.", "Seniors", "15 Days", "Free", true,
            listOf("Age 60+", "Income < $25k"), listOf("Age Proof", "Income Cert"), listOf("Monthly Pension", "Health Checkup"), listOf("Apply Online", "Verification", "Approval")
        ),
        SpecialService(
            "2", "Student Scholarship", "Financial aid for meritorious students.", "Students", "30 Days", "Free", true,
            listOf("Enrolled in University", "GPA > 3.5"), listOf("Transcripts", "Admission Letter"), listOf("Tuition Cover", "Living Expenses"), listOf("Register", "Upload Docs", "Merit List")
        ),
        SpecialService(
            "4", "MSME Registration", "Simplified registration for small businesses.", "Business", "7 Days", "Free", true,
            listOf("Investment < $1M", "Turnover < $5M"), listOf("Aadhaar", "PAN", "Business Proof"), listOf("Priority Lending", "Tax Exemption"), listOf("Udyam Portal", "OTP Verify", "Certificate")
        )
    )

    fun getDependencies() = listOf(
        DependencyItem("Social Security Admin", "SSN must be valid and match name.", "VERIFIED", Icons.Default.Security),
        DependencyItem("State Department", "Checks against outstanding payments.", "MANUAL", Icons.Default.AccountBalance)
    )
}