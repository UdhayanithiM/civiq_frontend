package com.example.civiq

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.civiq.ui.navigation.AppNavGraph
import com.example.civiq.ui.theme.CiviqTheme // Assuming default theme exists

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CiviqTheme {
                val navController = rememberNavController()
                // This replaces the <BrowserRouter> from App.tsx
                AppNavGraph(navController = navController)
            }
        }
    }
}