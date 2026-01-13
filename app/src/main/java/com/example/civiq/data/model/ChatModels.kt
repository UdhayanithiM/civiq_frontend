package com.example.civiq.data.model

import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class ChatMessage(
    val id: String = java.util.UUID.randomUUID().toString(),
    val text: String,
    val isFromUser: Boolean,
    val timestamp: String = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
)

// The "Brain" of the chatbot
class ChatRepository {

    suspend fun generateResponse(query: String): String {
        delay(1200) // Simulate AI thinking delay

        val q = query.lowercase()
        return when {
            q.contains("passport") -> "I can help you with passport services! Are you looking to:\n\n• Renew an existing passport (DS-82)\n• Apply for a first-time passport (DS-11)\n• Replace a lost/stolen passport\n\nWhich one applies to you?"

            q.contains("license") || q.contains("dmv") || q.contains("driver") -> "For driver's license services, I can assist with:\n\n• License renewal (online or in-person)\n• First-time license application\n• REAL ID upgrades\n\nMost renewals can be done online!"

            q.contains("tax") -> "I can help with tax services:\n\n• Property tax payments\n• Income tax filing assistance\n• Tax relief programs\n\nWhat specific tax service do you need?"

            q.contains("business") || q.contains("llc") -> "For business services, I can guide you through:\n\n• Business registration (LLC, Corporation)\n• Business licenses and permits\n• Tax ID (EIN) application"

            q.contains("vote") || q.contains("election") -> "For voter services:\n\n• Register to vote\n• Check your registration status\n• Find your polling location"

            else -> "I'd be happy to help! Could you provide more details about the service you're looking for?\n\nYou can ask about passports, licenses, taxes, or business registration."
        }
    }
}