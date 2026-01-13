package com.example.civiq.data.repository

import com.example.civiq.ui.navigation.ServiceType
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Data Models
data class DashboardStat(
    val label: String,
    val value: String,
    val trend: String,
    val type: StatType
)

enum class StatType { APPLICATIONS, TIME_SAVED, SERVICES_USED }

data class ActivityItem(
    val title: String,
    val status: String,
    val date: String,
    val progress: Float,
    val type: ServiceType // Linking to our Enum
)

data class EligibleService(
    val title: String,
    val category: String,
    val matchPercent: Int,
    val reason: String,
    val type: ServiceType,
    val isUrgent: Boolean
)

// Repository Interface
interface HomeRepository {
    fun getDashboardStats(): Flow<List<DashboardStat>>
    fun getRecentActivity(): Flow<List<ActivityItem>>
    fun getEligibleServices(): Flow<List<EligibleService>>
}

// Mock Implementation
class HomeRepositoryImpl : HomeRepository {
    override fun getDashboardStats() = flow {
        delay(500) // Simulate network
        emit(listOf(
            DashboardStat("Applications", "12", "+3 this month", StatType.APPLICATIONS),
            DashboardStat("Time Saved", "8.5h", "vs manual process", StatType.TIME_SAVED),
            DashboardStat("Services Used", "7", "across 4 categories", StatType.SERVICES_USED)
        ))
    }

    override fun getRecentActivity() = flow {
        delay(600)
        emit(listOf(
            ActivityItem("Passport Renewal", "In Progress", "Today, 10:23 AM", 0.65f, ServiceType.PASSPORT),
            ActivityItem("Property Tax", "Completed", "Yesterday", 1.0f, ServiceType.PROPERTY_TAX),
            ActivityItem("Vehicle Registration", "Pending", "Oct 24, 2023", 0.4f, ServiceType.VEHICLE)
        ))
    }

    override fun getEligibleServices() = flow {
        delay(800)
        emit(listOf(
            EligibleService("Passport Renewal", "Travel", 95, "Expires in 3 months", ServiceType.PASSPORT, true),
            EligibleService("Small Business Grant", "Business", 88, "Based on registration", ServiceType.BUSINESS_LICENSE, false),
            EligibleService("Property Tax Relief", "Housing", 82, "Senior discount qualified", ServiceType.PROPERTY_TAX, false)
        ))
    }
}