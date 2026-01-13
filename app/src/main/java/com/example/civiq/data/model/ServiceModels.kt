package com.example.civiq.data.model

import com.example.civiq.ui.navigation.ServiceType

data class ServiceData(
    val id: String,
    val type: ServiceType,
    val title: String,
    val department: String,
    val rating: String,
    val description: String,
    val time: String,
    val fee: String,
    val mode: String,
    val overview: String,
    val requirements: List<String>
)

object ServiceRepository {
    fun getService(type: ServiceType): ServiceData? {
        // Correctly look up from the Map using the key
        return MockServiceData.services[type]
    }
}

object MockServiceData {
    // Using a Map for fast lookup by ServiceType
    val services = mapOf(
        // 1. TRANSPORT
        ServiceType.VEHICLE to ServiceData(
            id = "vehicle-registration",
            type = ServiceType.VEHICLE,
            title = "Vehicle Registration Renewal",
            department = "Department of Motor Vehicles",
            rating = "4.7",
            description = "Renew your vehicle registration online before expiration.",
            time = "1-2 Weeks",
            fee = "$50-$200",
            mode = "Online",
            overview = "Keep your vehicle registration current to avoid penalties. Most states allow online renewal if your vehicle passed emissions testing and you have no outstanding violations.",
            requirements = listOf("Current Registration Card", "Vehicle Identification Number (VIN)", "Proof of Insurance", "Emissions Test Certificate", "Payment Method")
        ),
        ServiceType.DRIVER_LICENSE to ServiceData(
            id = "dl-renewal",
            type = ServiceType.DRIVER_LICENSE,
            title = "Driver's License Renewal",
            department = "Department of Motor Vehicles",
            rating = "4.7",
            description = "Renew your driver's license online or in-person.",
            time = "2-3 Weeks",
            fee = "$30-$50",
            mode = "Online",
            overview = "Renewing your driver's license is a straightforward process that can be completed online if you meet eligibility requirements (no address change, no medical restrictions).",
            requirements = listOf("Current Driver's License", "Vision Test Results", "Proof of Residency", "Social Security Number")
        ),

        // 2. TRAVEL
        ServiceType.PASSPORT to ServiceData(
            id = "passport",
            type = ServiceType.PASSPORT,
            title = "Passport Renewal (DS-82)",
            department = "Department of State",
            rating = "4.8",
            description = "Renew your adult passport by mail.",
            time = "6-8 Weeks",
            fee = "$130",
            mode = "Mail",
            overview = "The DS-82 form is used to renew a U.S. passport. Available for adults who have a 10-year passport that is still in their possession and undamaged.",
            requirements = listOf("Most Recent Passport", "New Passport Photo (2x2 inches)", "Check or Money Order", "Marriage Certificate (if name changed)")
        ),

        // 3. HEALTH
        ServiceType.MEDICAID to ServiceData(
            id = "medicaid",
            type = ServiceType.MEDICAID,
            title = "Medicaid Application",
            department = "Health & Human Services",
            rating = "4.6",
            description = "Apply for state health insurance for low-income individuals.",
            time = "30-45 Days",
            fee = "Free",
            mode = "Online",
            overview = "Medicaid provides health coverage to eligible low-income adults, children, pregnant women, elderly adults, and people with disabilities.",
            requirements = listOf("Proof of Income (Pay stubs/Tax returns)", "Social Security Numbers", "Proof of Citizenship/Immigration", "Proof of Residency")
        ),

        // 4. BUSINESS
        ServiceType.BUSINESS_LICENSE to ServiceData(
            id = "business-license",
            type = ServiceType.BUSINESS_LICENSE,
            title = "Business License Application",
            department = "Business Licensing Division",
            rating = "4.7",
            description = "Register your business and obtain operating license.",
            time = "1-2 Weeks",
            fee = "$50-$200",
            mode = "Online",
            overview = "A business license is required to legally operate most businesses. The application process includes business name registration and zoning approval.",
            requirements = listOf("Business Name & Structure", "Business Address", "Owner Identification", "Federal Tax ID (EIN)", "Zoning Approval")
        ),

        // 5. EDUCATION
        ServiceType.SCHOOL_ENROLLMENT to ServiceData(
            id = "school-enrollment",
            type = ServiceType.SCHOOL_ENROLLMENT,
            title = "Public School Enrollment",
            department = "School District",
            rating = "4.8",
            description = "Enroll children in K-12 public schools.",
            time = "1-2 Weeks",
            fee = "Free",
            mode = "Online",
            overview = "Registration for the upcoming school year. Open to all children residing within the district boundaries.",
            requirements = listOf("Birth Certificate", "Immunization Records", "Proof of Residency", "Parent/Guardian ID", "Previous School Records")
        ),

        // 6. HOUSING
        ServiceType.PROPERTY_TAX to ServiceData(
            id = "property-tax",
            type = ServiceType.PROPERTY_TAX,
            title = "Property Tax Payment",
            department = "County Tax Collector",
            rating = "4.6",
            description = "Pay annual property taxes online.",
            time = "Instant",
            fee = "Varies",
            mode = "Online",
            overview = "Pay your annual property taxes securely online. You can view payment history and current assessment details.",
            requirements = listOf("Property Tax Bill or Parcel Number", "Payment Method (Credit/Debit/Bank)", "Property Owner Info")
        ),

        // 7. VITAL RECORDS
        ServiceType.BIRTH_CERTIFICATE to ServiceData(
            id = "birth-cert",
            type = ServiceType.BIRTH_CERTIFICATE,
            title = "Birth Certificate Request",
            department = "Vital Records Office",
            rating = "4.8",
            description = "Request certified copy of birth certificate.",
            time = "2-4 Weeks",
            fee = "$25",
            mode = "Online",
            overview = "Order certified copies of birth certificates suitable for legal purposes (passport, ID, school enrollment).",
            requirements = listOf("Full Name at Birth", "Date & Place of Birth", "Parents' Names", "Valid Photo ID", "Payment Method")
        )
    )
}