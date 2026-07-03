package com.example.moodbiteai.data

data class FoodItem(
    val name: String,
    val imageUrl: String,
    val price: String = "₹150", // Default placeholder price
    val isStatic: Boolean = true
)

data class MoodData(
    val moodName: String,
    val foods: List<FoodItem>,
    val description: String,
    val keywords: List<String>
)
