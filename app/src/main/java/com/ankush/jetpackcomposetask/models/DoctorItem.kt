package com.ankush.jetpackcomposetask.models

import androidx.compose.ui.graphics.Color

data class DoctorItem(
    val name: String,
    val specialty: String,
    val rating: Double,
    val imagePlaceholderText: String, // Placeholder for image
    val backgroundColor: Color
)