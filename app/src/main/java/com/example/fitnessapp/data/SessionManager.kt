package com.example.fitnessapp.data

import android.content.Context

class SessionManager(context: Context) {

    private val prefs =
        context.getSharedPreferences("fitness_app", Context.MODE_PRIVATE)

    fun saveUser(email: String) {
        prefs.edit().putString("user_email", email).apply()
    }

    fun getUser(): String? {
        return prefs.getString("user_email", null)
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}