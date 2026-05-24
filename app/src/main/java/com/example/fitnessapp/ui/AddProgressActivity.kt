package com.example.fitnessapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.fitnessapp.R
import com.example.fitnessapp.data.ProgressRepository
import com.example.fitnessapp.model.Progress

class AddProgressActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_progress)

        val date = findViewById<EditText>(R.id.dateInput)
        val weight = findViewById<EditText>(R.id.weightInput)
        val calories = findViewById<EditText>(R.id.caloriesInput)

        val saveBtn = findViewById<Button>(R.id.saveProgressBtn)

        saveBtn.setOnClickListener {

            ProgressRepository.addProgress(
                Progress(
                    date.text.toString(),
                    weight.text.toString().toFloat(),
                    calories.text.toString().toInt()
                )
            )

            startActivity(
                Intent(this, DashboardActivity::class.java)
            )

            finish()
        }
    }
}