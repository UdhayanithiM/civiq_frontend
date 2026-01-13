package com.example.civiq.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

// --- AUTH ---
import com.example.civiq.ui.auth.SplashScreen
import com.example.civiq.ui.auth.OnboardingScreen
import com.example.civiq.ui.auth.LoginScreen
import com.example.civiq.ui.auth.SignupScreen
import com.example.civiq.ui.auth.ProfileSetupScreen

// --- MAIN TABS ---
import com.example.civiq.ui.home.HomeScreen
import com.example.civiq.ui.discover.DiscoverScreen
import com.example.civiq.ui.services.ServicesScreen
import com.example.civiq.ui.chat.ChatScreen
import com.example.civiq.ui.profile.ProfileScreen

// --- FLOWS ---
import com.example.civiq.ui.flow.ServiceDetailScreen
import com.example.civiq.ui.flow.EligibilityCheckScreen
import com.example.civiq.ui.flow.EligibilityResultScreen
import com.example.civiq.ui.services.SearchResultsScreen

// --- DOCUMENTS ---
import com.example.civiq.ui.documents.DocumentsScreen
import com.example.civiq.ui.documents.DocumentChecklistScreen

// --- HISTORY ---
import com.example.civiq.ui.history.HistoryScreen
import com.example.civiq.ui.history.ApplicationDetailScreen

// --- TOOLS ---
import com.example.civiq.ui.tools.CalculatorScreen
import com.example.civiq.ui.tools.OfficeLocatorScreen
import com.example.civiq.ui.tools.RejectionRiskScreen

// --- PROFILE/USER ---
import com.example.civiq.ui.profile.NotificationsScreen
import com.example.civiq.ui.profile.SavedServicesScreen
import com.example.civiq.ui.profile.ProfileEditScreen
import com.example.civiq.ui.profile.SettingsScreen
import com.example.civiq.ui.profile.LanguageSelectScreen
import com.example.civiq.ui.profile.ProfileStrengthScreen

// --- ADVANCED FLOWS ---
import com.example.civiq.ui.flow.AIRecommendationScreen
import com.example.civiq.ui.flow.IntentRecognitionScreen
import com.example.civiq.ui.flow.ServiceMatchScreen
import com.example.civiq.ui.flow.ProcessFlowScreen
import com.example.civiq.ui.flow.TimelineScreen
import com.example.civiq.ui.flow.ProcessComparisonScreen
import com.example.civiq.ui.services.SpecializedServicesScreen
import com.example.civiq.ui.flow.CrossDepartmentScreen

// --- SUPPORT ---
import com.example.civiq.ui.support.HelpScreen
import com.example.civiq.ui.support.AboutScreen
import com.example.civiq.ui.support.PrivacyScreen

@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        // ================= AUTH =================
        composable(Screen.Splash.route) {
            SplashScreen(onTimeout = {
                navController.navigate(Screen.Onboarding.route) { popUpTo(Screen.Splash.route) { inclusive = true } }
            })
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(onFinish = {
                navController.navigate(Screen.Login.route) { popUpTo(Screen.Onboarding.route) { inclusive = true } }
            })
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) { popUpTo(Screen.Login.route) { inclusive = true } }
                },
                onSignupClick = { navController.navigate(Screen.Signup.route) }
            )
        }
        composable(Screen.Signup.route) {
            SignupScreen(
                onSignupSuccess = {
                    navController.navigate(Screen.ProfileSetup.route)
                },
                onBackToLogin = { navController.popBackStack() }
            )
        }
        composable(Screen.ProfileSetup.route) {
            ProfileSetupScreen(navController)
        }

        // ================= MAIN TABS =================
        composable(Screen.Home.route) {
            HomeScreen(navController = navController, onServiceClick = { type ->
                navController.navigate(Screen.ServiceDetail.createRoute(type))
            })
        }
        composable(Screen.Discover.route) { DiscoverScreen(navController) }
        composable(Screen.Services.route) { ServicesScreen(navController) }
        composable(Screen.Chat.route) { ChatScreen(navController) }
        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController, onLogout = {
                navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } }
            })
        }

        // ================= SERVICE FLOWS =================
        composable(
            route = Screen.ServiceDetail.route,
            arguments = listOf(navArgument("serviceType") { type = NavType.StringType })
        ) { backStackEntry ->
            val type = ServiceType.valueOf(backStackEntry.arguments?.getString("serviceType") ?: "PASSPORT")

            // FIXED: Added navController, removed onBack
            ServiceDetailScreen(
                serviceType = type,
                navController = navController,
                onStartEligibility = { navController.navigate(Screen.EligibilityCheck.createRoute(type)) }
            )
        }
        composable(
            route = Screen.EligibilityCheck.route,
            arguments = listOf(navArgument("serviceType") { type = NavType.StringType })
        ) { backStackEntry ->
            val type = ServiceType.valueOf(backStackEntry.arguments?.getString("serviceType") ?: "PASSPORT")
            EligibilityCheckScreen(
                serviceType = type,
                onBack = { navController.popBackStack() },
                onNavigateToResult = {
                    navController.navigate(Screen.EligibilityResult.createRoute(type)) {
                        popUpTo(Screen.EligibilityCheck.route) { inclusive = true }
                    }
                }
            )
        }
        composable(
            route = Screen.EligibilityResult.route,
            arguments = listOf(navArgument("serviceType") { type = NavType.StringType })
        ) { backStackEntry ->
            val type = ServiceType.valueOf(backStackEntry.arguments?.getString("serviceType") ?: "PASSPORT")
            EligibilityResultScreen(
                serviceType = type,
                onHomeClick = { navController.navigate(Screen.Home.route) { popUpTo(Screen.Home.route) { inclusive = true } } },
                onStartApplication = { navController.navigate(Screen.Documents.route) },
                onCheckRisk = { navController.navigate(Screen.RejectionRisk.route) }
            )
        }
        composable(
            route = Screen.SearchResults.route,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            SearchResultsScreen(
                categoryName = backStackEntry.arguments?.getString("category") ?: "All",
                navController = navController
            )
        }

        // ================= USER FEATURES =================
        composable(Screen.Documents.route) { DocumentsScreen(navController) }
        composable(Screen.DocumentChecklist.route) { DocumentChecklistScreen(navController) }
        composable(Screen.History.route) { HistoryScreen(navController) }
        composable(
            route = Screen.ApplicationDetail.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            ApplicationDetailScreen(backStackEntry.arguments?.getString("id") ?: "", navController)
        }
        composable(Screen.Notifications.route) { NotificationsScreen(navController) }
        composable(Screen.SavedServices.route) { SavedServicesScreen(navController) }
        composable(Screen.ProfileEdit.route) { ProfileEditScreen(navController) }
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController, onLogout = {
                navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } }
            })
        }
        composable(Screen.LanguageSelect.route) { LanguageSelectScreen(navController) }
        composable(Screen.ProfileStrength.route) { ProfileStrengthScreen(navController) }

        // ================= TOOLS =================
        composable(Screen.FeeCalculator.route) { CalculatorScreen(navController) }
        composable(Screen.OfficeLocator.route) { OfficeLocatorScreen(navController) }
        composable(Screen.RejectionRisk.route) { RejectionRiskScreen(navController) }

        // ================= ADVANCED & AI =================
        composable(Screen.AIRecommendation.route) { AIRecommendationScreen(navController) }
        composable(
            route = Screen.IntentRecognition.route,
            arguments = listOf(navArgument("query") { type = NavType.StringType })
        ) { backStackEntry ->
            IntentRecognitionScreen(navController, backStackEntry.arguments?.getString("query") ?: "")
        }
        composable(Screen.ServiceMatch.route) { ServiceMatchScreen(navController) }
        composable(Screen.ProcessFlow.route) { ProcessFlowScreen(navController) }
        composable(Screen.Timeline.route) { TimelineScreen(navController) }
        composable(Screen.ProcessComparison.route) { ProcessComparisonScreen(navController) }
        composable(Screen.SpecializedServices.route) { SpecializedServicesScreen(navController) }
        composable(Screen.CrossDepartment.route) { CrossDepartmentScreen(navController) }

        // ================= SUPPORT =================
        composable(Screen.Help.route) { HelpScreen(navController) }
        composable(Screen.About.route) { AboutScreen(navController) }
        composable(Screen.Privacy.route) { PrivacyScreen(navController) }
    }
}