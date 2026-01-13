package com.example.civiq.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.civiq.ui.components.AppColors
import com.example.civiq.ui.components.AppHeader

@Composable
fun ProfileEditScreen(navController: NavController) {

    var name by remember { mutableStateOf("John Doe") }
    var email by remember { mutableStateOf("john.doe@example.com") }
    var phone by remember { mutableStateOf("+1 (555) 123-4567") }
    var address by remember { mutableStateOf("123 Main St, Springfield") }

    Scaffold(
        topBar = {
            // ✅ CORRECT: shared header
            AppHeader(
                navController = navController,
                title = "Edit Profile",
                showBack = true
            )
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Avatar
            Box(
                contentAlignment = Alignment.BottomEnd,
                modifier = Modifier.padding(bottom = 32.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = AppColors.Slate200,
                    modifier = Modifier
                        .size(96.dp)
                        .border(4.dp, Color.White, CircleShape)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            "JD",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.Slate500
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = AppColors.Blue900,
                    modifier = Modifier
                        .size(32.dp)
                        .border(2.dp, Color.White, CircleShape)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.CameraAlt,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            // Form fields
            ProfileField("Full Name", name) { name = it }
            ProfileField("Email", email) { email = it }
            ProfileField("Phone", phone) { phone = it }
            ProfileField("Address", address) { address = it }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.Blue900),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Save Changes", fontSize = 16.sp)
            }
        }
    }
}

@Composable
private fun ProfileField(
    label: String,
    value: String,
    onChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AppColors.Blue900
        )
    )
    Spacer(modifier = Modifier.height(16.dp))
}
