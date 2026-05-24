package com.example.fitnessapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fitnessapp.R
import com.example.fitnessapp.data.WorkoutRepository

class WorkoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_workout)

        val recyclerView = findViewById<RecyclerView>(R.id.workoutRecycler)
        val addBtn = findViewById<Button>(R.id.addWorkoutBtn)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter =
            WorkoutAdapter(WorkoutRepository.workouts)

        addBtn.setOnClickListener {
            startActivity(Intent(this, AddWorkoutActivity::class.java))
        }
    }
}