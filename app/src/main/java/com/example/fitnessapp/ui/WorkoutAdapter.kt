package com.example.fitnessapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fitnessapp.R
import com.example.fitnessapp.model.Workout

class WorkoutAdapter(
    private val workouts: List<Workout>
) : RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder>() {

    class WorkoutViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val title: TextView =
            view.findViewById(R.id.titleText)

        val duration: TextView =
            view.findViewById(R.id.durationText)

        val calories: TextView =
            view.findViewById(R.id.caloriesText)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WorkoutViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_workout, parent, false)

        return WorkoutViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: WorkoutViewHolder,
        position: Int
    ) {
        val workout = workouts[position]

        holder.title.text = workout.title
        holder.duration.text = workout.duration
        holder.calories.text = workout.calories
    }

    override fun getItemCount(): Int {
        return workouts.size
    }
}