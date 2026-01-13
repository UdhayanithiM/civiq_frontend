package com.example.civiq.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import com.example.civiq.ui.navigation.ServiceType

data class ServiceCategory(
    val title: String,
    val icon: ImageVector,
    val color: Color,
    val bg: Color,
    val services: List<CatalogService>
)

data class CatalogService(
    val title: String,
    val category: String,
    val type: String,
    val time: String,
    val fee: String,
    val popular: Boolean = false,
    val serviceId: ServiceType? = null // Maps to our enum if supported
)

object CatalogRepository {

    // Mapping your React 'SERVICES_BY_CATEGORY'
    fun getCategories(): List<ServiceCategory> = listOf(
        ServiceCategory("Transport", Icons.Default.DirectionsCar, Color(0xFF1E3A8A), Color(0xFFDBEAFE), listOf(
            CatalogService("Vehicle Registration Renewal", "Transport", "Renewal", "1-2 weeks", "$50-$200", true, ServiceType.VEHICLE),
            CatalogService("Driver's License Renewal", "Transport", "Renewal", "2-3 weeks", "$30-$50", true, ServiceType.DRIVER_LICENSE),
            CatalogService("Parking Permit Application", "Transport", "Permit", "1 week", "$25-$100"),
            CatalogService("Transit Pass Purchase", "Transport", "Purchase", "Instant", "$50-$150/mo")
        )),
        ServiceCategory("Housing", Icons.Default.Home, Color(0xFF166534), Color(0xFFDCFCE7), listOf(
            CatalogService("Property Tax Payment", "Housing", "Payment", "Instant", "Varies", true, ServiceType.PROPERTY_TAX),
            CatalogService("Affordable Housing App", "Housing", "Application", "6-12 months", "Free", true),
            CatalogService("Rental Assistance", "Housing", "Assistance", "2-4 weeks", "Free")
        )),
        ServiceCategory("Business", Icons.Default.Business, Color(0xFF6B21A8), Color(0xFFF3E8FF), listOf(
            CatalogService("Business License Application", "Business", "License", "1-2 weeks", "$50-$200", true, ServiceType.BUSINESS_LICENSE),
            CatalogService("Small Business Grant", "Business", "Grant", "6-8 weeks", "Free", true),
            CatalogService("Tax ID (EIN)", "Business", "Application", "Instant", "Free")
        )),
        ServiceCategory("Education", Icons.Default.School, Color(0xFFB45309), Color(0xFFFEF3C7), listOf(
            CatalogService("School Enrollment", "Education", "Enrollment", "1-2 weeks", "Free", true, ServiceType.SCHOOL_ENROLLMENT),
            CatalogService("Financial Aid (FAFSA)", "Education", "Application", "3-5 days", "Free", true)
        )),
        ServiceCategory("Health", Icons.Default.Favorite, Color(0xFF991B1B), Color(0xFFFEE2E2), listOf(
            CatalogService("Medicaid Application", "Health", "Application", "30-45 days", "Free", true, ServiceType.MEDICAID),
            CatalogService("Medicare Enrollment", "Health", "Enrollment", "2-4 weeks", "Varies")
        )),
        ServiceCategory("Travel", Icons.Default.Flight, Color(0xFF0E7490), Color(0xFFCFFAFE), listOf(
            CatalogService("Passport Renewal", "Travel", "Renewal", "6-8 weeks", "$130", true, ServiceType.PASSPORT),
            CatalogService("New Passport Application", "Travel", "Application", "8-11 weeks", "$165")
        )),
        ServiceCategory("More", Icons.Default.GridView, Color(0xFF374151), Color(0xFFF3F4F6), listOf(
            CatalogService("Birth Certificate Request", "More", "Records", "2-4 weeks", "$25-$50", true, ServiceType.BIRTH_CERTIFICATE),
            CatalogService("Voter Registration", "More", "Registration", "2-3 weeks", "Free")
        ))
    )

    // Helper for Search
    fun searchServices(query: String): List<CatalogService> {
        val allServices = getCategories().flatMap { it.services }
        return if (query.isBlank()) emptyList()
        else allServices.filter {
            it.title.contains(query, ignoreCase = true) || it.type.contains(query, ignoreCase = true)
        }
    }
}