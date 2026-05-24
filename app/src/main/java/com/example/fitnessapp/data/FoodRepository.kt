package com.example.fitnessapp.data

import com.example.fitnessapp.model.Food

object FoodRepository {

    val foods = mutableListOf(
        Food("Chicken Breast", 300),
        Food("Rice", 200),
        Food("Apple", 95)
    )

    fun addFood(food: Food) {
        foods.add(food)
    }

    fun getTotalCalories(): Int {
        return foods.sumOf { it.calories }
    }
}