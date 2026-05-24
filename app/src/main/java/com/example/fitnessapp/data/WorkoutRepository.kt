package com.example.fitnessapp.data

import com.example.fitnessapp.model.Workout

object WorkoutRepository {

    val workouts = mutableListOf(
        Workout("Push Day", "60 min", "500 kcal"),
        Workout("Leg Day", "90 min", "800 kcal"),
        Workout("Cardio", "45 min", "400 kcal")
    )

    fun addWorkout(workout: Workout) {
        workouts.add(workout)
    }
}