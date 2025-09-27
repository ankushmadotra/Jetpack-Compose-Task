package com.ankush.jetpackcomposetask.models

data class AppointmentDetails(
    val id: Int,
    val doctorName: String,
    val specialty: String,
    val dateTime: String,
    val imageResId: Int = 0 // Placeholder for doctor's image
)