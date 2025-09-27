package com.ankush.jetpackcomposetask.models

data class Category(
    val id: Int,
    val name: String,
    val imageResId: Int // <-- Changed to Int for R.drawable.* ID
)
