package com.zenithflow.app.data.model

import androidx.annotation.DrawableRes
import java.time.LocalTime

data class ServiceModel(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val durationMinutes: Int = 90,
    val features: List<String> = emptyList(),
    @DrawableRes val imageRes: Int,
)
