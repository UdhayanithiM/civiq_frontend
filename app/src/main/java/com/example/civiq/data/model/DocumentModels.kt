package com.example.civiq.data.model

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*

enum class DocStatus { VERIFIED, PENDING, EXPIRED }
enum class DocType { IDENTITY, TRAVEL, HEALTH, FINANCE, GENERAL }

data class DocumentItem(
    val id: String,
    val title: String,
    val number: String,
    val status: DocStatus,
    val type: DocType
)

data class ChecklistItem(
    val id: String,
    val title: String,
    val description: String,
    var isChecked: Boolean = false
)

object DocumentsRepository {

    fun getDocuments() = listOf(
        DocumentItem("1", "Aadhaar Card", "XXXX XXXX 1234", DocStatus.VERIFIED, DocType.IDENTITY),
        DocumentItem("2", "Voter ID", "ABC1234567", DocStatus.VERIFIED, DocType.IDENTITY),
        DocumentItem("3", "Driving License", "DL-XX-XXXX-1234", DocStatus.VERIFIED, DocType.IDENTITY),
        DocumentItem("4", "PAN Card", "ABCDE1234F", DocStatus.VERIFIED, DocType.FINANCE),
        DocumentItem("5", "Passport", "A12345678", DocStatus.PENDING, DocType.TRAVEL)
    )

    fun getChecklist() = listOf(
        ChecklistItem("form", "Completed DS-82 Form", "Signed and dated"),
        ChecklistItem("passport", "Current Passport", "Original document required"),
        ChecklistItem("photo", "Passport Photo", "2x2 inch, white background"),
        ChecklistItem("fee", "Application Fee", "Check or money order for $130")
    )
}