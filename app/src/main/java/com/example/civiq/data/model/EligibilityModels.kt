package com.example.civiq.data.model

import com.example.civiq.ui.navigation.ServiceType

// --- 1. The Data Structure ---

data class Question(
    val id: Int,
    val text: String,
    val options: List<String>
)

data class EligibilityResultData(
    val isEligible: Boolean,
    val title: String,
    val message: String,
    // Primary Card (e.g., "What to Prepare")
    val primaryCardTitle: String,
    val primaryCardItems: List<String>,
    // Optional Secondary Card (e.g., "Payment Fees" or "Need Help?")
    val secondaryCardTitle: String? = null,
    val secondaryCardItems: List<Pair<String, String>>? = null, // Label + Value
    // Styling
    val themeColor: Long
)

// --- 2. The Content Repository ---

object EligibilityRepository {
    fun getQuestions(type: ServiceType): List<Question> {
        return MockQuestionBank.getQuestions(type)
    }
}

object MockQuestionBank {
    fun getQuestions(type: ServiceType) = when(type) {
        ServiceType.PASSPORT -> listOf(
            Question(1, "Do you have your most recent passport in your possession?", listOf("Yes", "No")),
            Question(2, "Was your passport issued less than 15 years ago?", listOf("Yes", "No")),
            Question(3, "Was your passport issued when you were 16 or older?", listOf("Yes", "No")),
            Question(4, "Is your current passport undamaged?", listOf("Yes", "No"))
        )
        // Default questions for others for now
        else -> listOf(
            Question(1, "Are you a resident of this state?", listOf("Yes", "No")),
            Question(2, "Do you have a valid ID?", listOf("Yes", "No")),
            Question(3, "Is your previous record clear?", listOf("Yes", "No"))
        )
    }
}

object MockEligibilityResults {

    fun getResult(type: ServiceType): EligibilityResultData {
        return when (type) {
            ServiceType.PASSPORT -> EligibilityResultData(
                isEligible = true,
                title = "You're Eligible!",
                message = "You qualify for passport renewal by mail using Form DS-82.",
                primaryCardTitle = "Next Steps",
                primaryCardItems = listOf(
                    "Complete DS-82 form online or print it",
                    "Get a new passport photo (2x2 inches)",
                    "Include your most recent passport",
                    "Pay $130 fee (check or money order)"
                ),
                themeColor = 0xFF1E3A8A // Blue 900
            )

            ServiceType.BIRTH_CERTIFICATE -> EligibilityResultData(
                isEligible = true,
                title = "You Can Order Online!",
                message = "You're eligible to request a birth certificate online.",
                primaryCardTitle = "What to Prepare",
                primaryCardItems = listOf(
                    "Full name at birth and date of birth",
                    "Place of birth (city, county)",
                    "Parents' full names",
                    "Photo of your valid ID (upload)",
                    "Payment method (credit/debit card)"
                ),
                themeColor = 0xFFE11D48 // Rose 600
            )

            ServiceType.BUSINESS_LICENSE -> EligibilityResultData(
                isEligible = true,
                title = "Ready to Apply!",
                message = "You can start your business license application.",
                primaryCardTitle = "Required for Application",
                primaryCardItems = listOf(
                    "Business name and structure",
                    "Federal Tax ID (EIN)",
                    "Business address and zoning approval",
                    "Owner information and contact details"
                ),
                themeColor = 0xFF7C3AED // Purple 600
            )

            ServiceType.DRIVER_LICENSE -> EligibilityResultData(
                isEligible = true,
                title = "Renew Online!",
                message = "You're eligible to renew your driver's license online.",
                primaryCardTitle = "What You'll Need",
                primaryCardItems = listOf(
                    "Current driver license number",
                    "Social Security Number",
                    "Credit/debit card for payment",
                    "Complete online vision screening"
                ),
                themeColor = 0xFF0F172A // Slate 900
            )

            ServiceType.MEDICAID -> EligibilityResultData(
                isEligible = true,
                title = "You May Qualify!",
                message = "Based on your answers, you likely qualify for Medicaid coverage.",
                primaryCardTitle = "Next Steps to Apply",
                primaryCardItems = listOf(
                    "Complete full application online",
                    "Gather income and citizenship documents",
                    "Upload required documentation",
                    "Wait 30-45 days for decision"
                ),
                secondaryCardTitle = "Need Application Help?",
                secondaryCardItems = listOf(
                    "Free assistance available" to "Call: 1-800-MEDICAID"
                ),
                themeColor = 0xFF059669 // Green 600
            )

            ServiceType.PROPERTY_TAX -> EligibilityResultData(
                isEligible = true,
                title = "Ready to Pay!",
                message = "You can look up your property and pay taxes online.",
                primaryCardTitle = "Next Steps",
                primaryCardItems = listOf(
                    "Enter your property address or parcel number",
                    "Review your tax bill and amount due",
                    "Choose payment method (card or bank account)",
                    "Complete payment and receive instant receipt"
                ),
                secondaryCardTitle = "Payment Fees",
                secondaryCardItems = listOf(
                    "Credit/Debit Card:" to "2.5% fee",
                    "Bank Account (ACH):" to "$1.50 flat fee"
                ),
                themeColor = 0xFF059669 // Emerald 600
            )

            ServiceType.SCHOOL_ENROLLMENT -> EligibilityResultData(
                isEligible = true,
                title = "Enroll Online!",
                message = "You can complete enrollment online for your child.",
                primaryCardTitle = "Documents to Upload",
                primaryCardItems = listOf(
                    "Birth certificate (scan or photo)",
                    "Immunization records",
                    "Proof of residency (utility bill)",
                    "Parent/guardian ID"
                ),
                themeColor = 0xFFEA580C // Orange 600
            )

            ServiceType.VEHICLE -> EligibilityResultData(
                isEligible = true,
                title = "Renew Online!",
                message = "You can complete your vehicle registration renewal online right now.",
                primaryCardTitle = "What You'll Need",
                primaryCardItems = listOf(
                    "Current registration card or VIN",
                    "Proof of insurance",
                    "Payment method (credit/debit card)",
                    "Current mileage reading"
                ),
                themeColor = 0xFFDC2626 // Red 600
            )
        }
    }
}