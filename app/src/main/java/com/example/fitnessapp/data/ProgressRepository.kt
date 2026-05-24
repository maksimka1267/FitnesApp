package com.example.fitnessapp.data

import com.example.fitnessapp.model.Progress

object ProgressRepository {

    val progressList = mutableListOf(
        Progress("Mon", 80f, 2000),
        Progress("Tue", 79.5f, 1800),
        Progress("Wed", 79f, 2100),
        Progress("Thu", 78.8f, 1900)
    )

    fun addProgress(progress: Progress) {
        progressList.add(progress)
    }
}