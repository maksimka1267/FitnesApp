package com.example.fitnessapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.fitnessapp.R
import com.example.fitnessapp.data.FoodRepository
import com.example.fitnessapp.model.Food

class AddFoodActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_food)

        val foodName =
            findViewById<EditText>(R.id.foodNameInput)

        val calories =
            findViewById<EditText>(R.id.caloriesInput)

        val saveBtn =
            findViewById<Button>(R.id.saveFoodBtn)

        saveBtn.setOnClickListener {

            FoodRepository.addFood(
                Food(
                    foodName.text.toString(),
                    calories.text.toString().toInt()
                )
            )

            startActivity(
                Intent(this, NutritionActivity::class.java)
            )

            finish()
        }
    }
}