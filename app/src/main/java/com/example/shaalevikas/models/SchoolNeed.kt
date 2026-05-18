package com.example.shaalevikas.models

data class SchoolNeed(
    val id: String,
    val title: String,
    val description: String,
    val costEstimate: Double,
    val fundsCollected: Double,
    val imageUrl: String? = null,
    val isCompleted: Boolean = false
) {
    val progress: Float
        get() = if (costEstimate > 0) (fundsCollected / costEstimate).toFloat().coerceIn(0f, 1f) else 0f
}

data class Donor(
    val name: String,
    val amount: Double,
    val message: String? = null
)
