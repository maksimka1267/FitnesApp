package com.example.fitnessapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fitnessapp.R
import com.example.fitnessapp.model.Food

class FoodAdapter(
    private val foods: List<Food>
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    class FoodViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val foodName =
            view.findViewById<TextView>(R.id.foodName)

        val foodCalories =
            view.findViewById<TextView>(R.id.foodCalories)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FoodViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_food, parent, false)

        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: FoodViewHolder,
        position: Int
    ) {
        val food = foods[position]

        holder.foodName.text = food.name
        holder.foodCalories.text =
            "${food.calories} kcal"
    }

    override fun getItemCount(): Int {
        return foods.size
    }
}