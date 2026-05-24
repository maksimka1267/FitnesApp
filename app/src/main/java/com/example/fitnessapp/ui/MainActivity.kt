package com.example.fitnessapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.fitnessapp.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val dashboardBtn =
            findViewById<Button>(R.id.dashboardBtn)

        dashboardBtn.setOnClickListener {
            startActivity(
                Intent(this, DashboardActivity::class.java)
            )
        }
        val nutritionBtn =
            findViewById<Button>(R.id.nutritionBtn)

        nutritionBtn.setOnClickListener {
            startActivity(
                Intent(this, NutritionActivity::class.java)
            )
        }
        val workoutBtn = findViewById<Button>(R.id.workoutBtn)

        workoutBtn.setOnClickListener {
            startActivity(Intent(this, WorkoutActivity::class.java))
        }
        val profileBtn = findViewById<Button>(R.id.profileBtn)

        profileBtn.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}
