package com.example.fitnessapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fitnessapp.R
import com.example.fitnessapp.data.FoodRepository

class NutritionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_nutrition)

        val recycler =
            findViewById<RecyclerView>(R.id.foodRecycler)

        val totalCalories =
            findViewById<TextView>(R.id.totalCaloriesText)

        val addFoodBtn =
            findViewById<Button>(R.id.addFoodBtn)

        recycler.layoutManager =
            LinearLayoutManager(this)

        recycler.adapter =
            FoodAdapter(FoodRepository.foods)

        totalCalories.text =
            "Total calories: ${FoodRepository.getTotalCalories()} kcal"

        addFoodBtn.setOnClickListener {
            startActivity(
                Intent(this, AddFoodActivity::class.java)
            )
        }
    }
}