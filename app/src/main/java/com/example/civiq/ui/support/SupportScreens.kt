package com.example.civiq.ui.support

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.ui.navigation.Screen

@Composable
fun HelpScreen(navController: NavController) {
    Scaffold(
        topBar = { SimpleTopBar("Help & Support", navController) },
        containerColor = Color(0xFFF8FAFC)
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            SupportOption(Icons.Default.Chat, "Chat with AI Assistant", "Instant answers 24/7", Color(0xFF1E3A8A), Color(0xFFDBEAFE)) { navController.navigate(Screen.Chat.route) }
            Spacer(modifier = Modifier.height(12.dp))
            SupportOption(Icons.Default.Phone, "Call Support", "Mon-Fri, 9am - 5pm EST", Color(0xFF14532D), Color(0xFFDCFCE7)) { /* Call Intent */ }
            Spacer(modifier = Modifier.height(12.dp))
            SupportOption(Icons.Default.Email, "Email Us", "Response within 24 hours", Color(0xFF581C87), Color(0xFFF3E8FF)) { /* Email Intent */ }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Common Topics", fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
            Spacer(modifier = Modifier.height(12.dp))

            val topics = listOf("How to reset password", "Document upload issues", "Payment refunds", "App troubleshooting")
            topics.forEach { topic ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                ) {
                    Text(topic, modifier = Modifier.padding(16.dp), fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun AboutScreen(navController: NavController) {
    Scaffold(
        topBar = { SimpleTopBar("About CIVIQ", navController) },
        containerColor = Color(0xFFF8FAFC)
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(color = Color(0xFF1E3A8A), shape = RoundedCornerShape(24.dp), modifier = Modifier.size(80.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.VerifiedUser, null, tint = Color.White, modifier = Modifier.size(40.dp))
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("CIVIQ", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Version 1.0.2", fontSize = 14.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(32.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Text(
                    "CIVIQ is an AI-powered citizen interaction assistant designed to simplify government services.\n\nOur mission is to make government accessible, transparent, and efficient.",
                    modifier = Modifier.padding(24.dp),
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = Color(0xFF475569)
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            TextButton(onClick = { navController.navigate(Screen.Privacy.route) }) { Text("Privacy Policy") }
            Text("© 2026 Government Digital Service", fontSize = 12.sp, color = Color.LightGray)
        }
    }
}

@Composable
fun PrivacyScreen(navController: NavController) {
    Scaffold(
        topBar = { SimpleTopBar("Privacy & Data", navController) },
        containerColor = Color(0xFFF8FAFC)
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF)), modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Security, null, tint = Color(0xFF1E3A8A))
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Your Data is Secure", fontWeight = FontWeight.Bold, color = Color(0xFF1E3A8A))
                        Text("Government-grade encryption. We never sell your data.", fontSize = 12.sp, color = Color(0xFF1E40AF))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            PrivacyItem(Icons.Default.Lock, "Data Encryption", "All data transmitted using TLS 1.3 standards.")
            Spacer(modifier = Modifier.height(16.dp))
            PrivacyItem(Icons.Default.Visibility, "Transparency", "Request a copy of your data or deletion at any time.")

            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = { /* Download */ }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE2E8F0), contentColor = Color.Black)) { Text("Download My Data") }
            Spacer(modifier = Modifier.height(12.dp))
            TextButton(onClick = { /* Delete */ }, modifier = Modifier.fillMaxWidth()) { Text("Delete Account", color = Color.Red) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleTopBar(title: String, navController: NavController) {
    TopAppBar(
        title = { Text(title, fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, "Back")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF8FAFC))
    )
}

@Composable
fun SupportOption(icon: ImageVector, title: String, sub: String, iconColor: Color, bgColor: Color, onClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth().clickable { onClick() }
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = bgColor, shape = CircleShape, modifier = Modifier.size(40.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = iconColor, modifier = Modifier.size(20.dp)) }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold)
                Text(sub, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun PrivacyItem(icon: ImageVector, title: String, desc: String) {
    Row {
        Icon(icon, null, tint = Color.Gray)
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, fontWeight = FontWeight.Bold)
            Text(desc, fontSize = 12.sp, color = Color.Gray)
        }
    }
}