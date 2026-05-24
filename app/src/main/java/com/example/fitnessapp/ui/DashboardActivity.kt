package com.example.fitnessapp.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fitnessapp.R
import com.example.fitnessapp.data.FoodRepository
import com.example.fitnessapp.data.ProgressRepository

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_dashboard)

        val weightText =
            findViewById<TextView>(R.id.weightText)

        val caloriesText =
            findViewById<TextView>(R.id.caloriesText)

        val progressText =
            findViewById<TextView>(R.id.progressText)

        val latest = ProgressRepository.progressList.last()

        weightText.text = "Weight: ${latest.weight} kg"

        caloriesText.text =
            "Calories today: ${FoodRepository.getTotalCalories()} kcal"

        progressText.text =
            "Entries: ${ProgressRepository.progressList.size}"
    }
}