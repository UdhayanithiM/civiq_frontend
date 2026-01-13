package com.example.civiq.ui.navigation

/**
 * Defines the supported Service Types for the app.
 * This Enum allows us to parameterize screens (e.g., ServiceDetail/PASSPORT)
 * instead of creating 50 separate screen files.
 */
enum class ServiceType {
    PASSPORT,
    VEHICLE,
    DRIVER_LICENSE,
    MEDICAID,
    BUSINESS_LICENSE,
    SCHOOL_ENROLLMENT,
    PROPERTY_TAX,
    BIRTH_CERTIFICATE
}

/**
 * Defines all navigation routes in the app.
 * Using a sealed class ensures type safety and prevents typos in route strings.
 */
sealed class Screen(val route: String) {

    // --- 1. Auth & Entry ---
    data object Splash : Screen("splash")
    data object Onboarding : Screen("onboarding")
    data object Login : Screen("login")
    data object Signup : Screen("signup")
    data object OTPVerification : Screen("otp_verification") // Added
    data object ProfileSetup : Screen("profile_setup")

    // --- 2. Main Tabs ---
    data object Home : Screen("home")
    data object Discover : Screen("discover")
    data object Services : Screen("services")
    data object Chat : Screen("chat")
    data object Profile : Screen("profile")

    // --- 3. Service Flow (Dynamic) ---
    data object ServiceDetail : Screen("service_detail/{serviceType}") {
        fun createRoute(type: ServiceType) = "service_detail/${type.name}"
    }
    data object EligibilityCheck : Screen("eligibility_check/{serviceType}") {
        fun createRoute(type: ServiceType) = "eligibility_check/${type.name}"
    }
    data object EligibilityResult : Screen("eligibility_result/{serviceType}") {
        fun createRoute(type: ServiceType) = "eligibility_result/${type.name}"
    }
    data object SearchResults : Screen("search_results/{category}") {
        fun createRoute(category: String) = "search_results/$category"
    }

    // --- 4. User Features ---
    data object Documents : Screen("documents")
    data object DocumentChecklist : Screen("document_checklist")
    data object History : Screen("history")
    data object ApplicationDetail : Screen("application_detail/{id}") {
        fun createRoute(id: String) = "application_detail/$id"
    }
    data object Notifications : Screen("notifications")
    data object SavedServices : Screen("saved_services")
    data object ProfileEdit : Screen("profile_edit")
    data object Settings : Screen("settings")
    data object LanguageSelect : Screen("language_select")

    // --- 5. Tools & Utilities ---
    data object FeeCalculator : Screen("fee_calculator")
    data object OfficeLocator : Screen("office_locator")
    data object RejectionRisk : Screen("rejection_risk")

    // --- 6. Advanced/AI Flows ---
    data object AIRecommendation : Screen("ai_recommendation")
    data object IntentRecognition : Screen("intent_recognition/{query}") {
        fun createRoute(query: String) = "intent_recognition/$query"
    }
    data object ServiceMatch : Screen("service_match")
    data object ProcessFlow : Screen("process_flow")
    data object Timeline : Screen("timeline")
    data object ProcessComparison : Screen("process_comparison")
    data object ProfileStrength : Screen("profile_strength")
    data object SpecializedServices : Screen("specialized_services")
    data object CrossDepartment : Screen("cross_department")

    // --- 7. Support Pages ---
    data object Help : Screen("help")
    data object FAQ : Screen("faq") // Added
    data object About : Screen("about")
    data object Privacy : Screen("privacy")
}