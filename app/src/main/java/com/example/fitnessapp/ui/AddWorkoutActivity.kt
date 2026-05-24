package com.example.fitnessapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.fitnessapp.R
import com.example.fitnessapp.data.WorkoutRepository
import com.example.fitnessapp.model.Workout

class AddWorkoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_workout)

        val title = findViewById<EditText>(R.id.titleInput)
        val duration = findViewById<EditText>(R.id.durationInput)
        val calories = findViewById<EditText>(R.id.caloriesInput)

        val saveBtn = findViewById<Button>(R.id.saveWorkoutBtn)

        saveBtn.setOnClickListener {

            WorkoutRepository.addWorkout(
                Workout(
                    title.text.toString(),
                    duration.text.toString(),
                    calories.text.toString()
                )
            )

            startActivity(Intent(this, WorkoutActivity::class.java))
            finish()
        }
    }
}